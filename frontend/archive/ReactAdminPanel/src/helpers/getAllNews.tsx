export const getAllNews = async () => {
  return await fetch('http://172.17.1.36:7001/api/v1/info-service/news/?context=all')
    .then((response) => {
      if (response.ok) {
        return response.json();
      } else {
        throw new Error('Ошибка сети');
      }
    })
    .then((data) => data.results);
};
