//package ru.astondevs.mycare.controller;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//import org.junit.jupiter.api.Test;
//import org.junit.runner.RunWith;
//import org.mockito.Mockito;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//import org.springframework.test.context.junit4.SpringRunner;
//import org.springframework.test.web.servlet.MockMvc;
//import ru.astondevs.mycare.service.NewsService;
//import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
//import ru.astondevs.mycare.util.ConstUtil;
//
//@RunWith(SpringRunner.class)
//@WebMvcTest(PromoNewsController.class)
//class PromoNewsControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//    @MockitoBean
//    private NewsService newsService;
//
//    @Test
//    void deleteNews_success() throws Exception {
//        Mockito.doNothing().when(newsService).deleteNews(ConstUtil.NEWS_TEST_ID);
//
//        mockMvc.perform(delete(ConstUtil.DELETE_NEWS_URL, ConstUtil.NEWS_TEST_ID))
//            .andDo(print())
//            .andExpect(status().isNoContent());
//    }
//}