FROM python:3.11-bullseye

ENV PYTHONDONTWRITEBYTECODE 1
ENV PYTHONUNBUFFERED 1

RUN mkdir -p /python-info-service
WORKDIR /python-info-service

COPY ./requirements.txt .

RUN python -m pip install --upgrade pip \
    && pip install -r ./requirements.txt

COPY . .

RUN chmod +x ./infra/run.sh

CMD ["./infra/run.sh"]