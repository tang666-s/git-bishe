import axios from 'axios'

const request = axios.create({
    baseURL: '/api',
    timeout: 5000
})

// 请求拦截器
request.interceptors.request.use(config => {

    const token = localStorage.getItem('token');

    if (token) {
        config.headers.token = token;
    }

    return config;

}, error => {
    return Promise.reject(error);
});

// 响应拦截器
request.interceptors.response.use(
    response => {

        let res = response.data;

        if (response.config.responseType === 'blob') {
            return res;
        }

        if (typeof res === 'string') {
            res = res ? JSON.parse(res) : res;
        }

        return res;
    },
    error => {
        console.log('err', error);
        return Promise.reject(error);
    }
);

export default request;