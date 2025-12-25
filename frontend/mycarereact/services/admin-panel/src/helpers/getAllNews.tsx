export const getAllNews = async () => {
  // return await fetch('http://172.17.1.36:7001/api/v1/info-service/news/?context=all');
  return await fetch('http://172.17.1.36:7001/api/v1/info-service/news/');
  // .then((response) => {
  //   if (response.ok) {
  //     return response.json();
  //   } else {
  //     throw new Error('Ошибка сети');
  //   }
  // })
  // .catch((resp) => console.log(resp))
  // .then((data) => console.log(data.results));
};

export const getAllDrafts = async () => {
  return await fetch('http://172.17.1.36:7001/api/v1/info-service/news/?context=all');
  // .then((response) => {
  //   if (response.ok) {
  //     return response.json();
  //   } else {
  //     throw new Error('Ошибка сети');
  //   }
  // })
  // .catch((resp) => console.log(resp))
  // .then((data) => console.log(data.results));
};
