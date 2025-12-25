#!/bin/sh
python manage.py makemigrations information --fake
python manage.py makemigrations offices --fake
python manage.py makemigrations public_info --fake

python manage.py makemigrations

python manage.py migrate

# python ./scripts/clear_db.py
# python ./scripts/faking_db.py
python manage.py runserver 0.0.0.0:8000