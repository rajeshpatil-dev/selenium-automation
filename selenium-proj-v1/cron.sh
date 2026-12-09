sleep 5s
echo "*********Running cron*********"
winpty docker exec -it gf-web-release-6131 bash -c 'php /data/www/givingforce.com/givingforce/scripts/cron.php'
echo "*********Finished Running Cron*********"
sleep 10s