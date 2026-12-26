FROM node:22-bookworm

RUN apt-get update && apt-get install -y \
  git \
  curl \
  jq \
  && rm -rf /var/lib/apt/lists/*

# The Java project's JDK; Node, from the base image, runs the agent and Númenor.
COPY --from=docker.io/library/eclipse-temurin:21-jdk /opt/java/openjdk /opt/java/openjdk
ENV JAVA_HOME=/opt/java/openjdk

ARG AGENT_UID=1000
ARG AGENT_GID=1000

RUN groupmod -o -g $AGENT_GID node && usermod -o -u $AGENT_UID -g $AGENT_GID -d /home/agent -m -l agent node
COPY ca-certs/ /usr/local/share/ca-certificates/extra/
RUN update-ca-certificates; cat /usr/local/share/ca-certificates/extra/*.crt > /usr/local/share/extra-ca.pem 2>/dev/null || true; touch /usr/local/share/extra-ca.pem
ENV NODE_EXTRA_CA_CERTS=/usr/local/share/extra-ca.pem

USER ${AGENT_UID}:${AGENT_GID}

RUN curl -fsSL https://claude.ai/install.sh | bash

ENV PATH="/home/agent/.local/bin:$JAVA_HOME/bin:$PATH"

WORKDIR /home/agent

ENTRYPOINT ["sleep", "infinity"]
