package com.demo.fusion.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.demo.fusion.model.entity.FusionResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.dao.DataIntegrityViolationException;

@DataJpaTest
class FusionResultRepositoryTests {

    @Autowired
    private FusionResultRepository repository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void readsBackASavedResultByItsTransactionId() {
        var saved = repository.saveAndFlush(result("7"));
        entityManager.clear();

        assertThat(repository.findByTransactionId("7")).get().satisfies(found -> {
            assertThat(found).isNotSameAs(saved);
            assertThat(found.getId()).isNotNull().isEqualTo(saved.getId());
            assertThat(found.getMarvelCharacter()).isEqualTo("Iron Man");
            assertThat(found.getCreatedAt()).isNotNull();
        });
        assertThat(repository.findByTransactionId("8")).isEmpty();
    }

    @Test
    void refusesTwoResultsWithTheSameTransactionId() {
        repository.saveAndFlush(result("7"));
        var duplicate = result("7");

        assertThatThrownBy(() -> repository.saveAndFlush(duplicate))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    private static FusionResult result(String transactionId) {
        return FusionResult.builder()
                .transactionId(transactionId)
                .marvelCharacter("Iron Man")
                .strategy("POWER")
                .status("SUCCESS")
                .build();
    }
}
