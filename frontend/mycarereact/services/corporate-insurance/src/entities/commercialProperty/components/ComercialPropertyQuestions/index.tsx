import { FC, memo } from 'react';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';
import { Accordion, AccordionDetails, AccordionSummary, Box, Typography } from '@mui/material';

import styles from './ComercialPropertyQuestions.module.scss';

const ComercialPropertyQuestions: FC = () => {
  return (
    <Box sx={{ mt: 7 }}>
      <Accordion sx={{ marginBottom: '20px', borderRadius: '10px' }}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls='panel1-content'
          id='panel1-header'
        >
          <Typography variant='body1' fontWeight='medium'>
            Как рассчитывается страховая премия?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' sx={{ mb: 2 }}>
            Размер страховой премии рассчитывается в зависимости от тарифа, установленного
            сотрудниками компании «My Care», а также страховой суммы, определенной исходя из
            залоговой стоимости или полной стоимости застрахованного имущества. Тарифы в первую
            очередь зависят от местонахождения, площади и типа коммерческой недвижимости, а также от
            страховых рисков. Одно и то же оборудование, или, тем более, одинаковые здания и мебель
            будут подвергаться разному уровню риска на предприятиях разных отраслей, и тарифы для
            страхования этого имущества тоже будут разными.
          </Typography>
          <Typography variant='body1'>
            Помочь определиться со страховыми рисками, условиями страхования (страховой суммой,
            франшизами, лимитами и пр.), а также рассчитать стоимость страховки помогут специалисты
            компании «My Care».
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion
        sx={{
          marginBottom: '20px',
          borderRadius: '10px',
          '&:before': {
            display: 'none',
          },
        }}
      >
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls='panel2-content'
          id='panel2-header'
        >
          <Typography variant='body1' fontWeight='medium'>
            Возмещение каких расходов страхователя, связанных с наступлением страхового случая,
            можно получить дополнительно?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' component='div'>
            <ul className={styles.bulletList}>
              <li className={styles.listElement}>
                Расчистку территории от последствий возникновения ущерба, включая вывоз на ближайшую
                свалку мусора, остатков поврежденного в результате страхового случая имущества,
                элементов отделки или частей конструкции;
              </li>
              <li className={styles.listElement}>
                Ограждение, укрепление, обшивке материалами, герметизации или поддержке зданий,
                сооружений или застрахованного имущества для обеспечения их безопасности;
              </li>
              <li className={styles.listElement}>
                Перемещение и защиту – расходы, понесенные вследствие того, что в процессе
                восстановления застрахованного имущества до состояния, в котором оно находилось
                непосредственно перед наступлением страхового случая, другое имущество должно быть
                перемещено, изменено или защищено;
              </li>
              <li className={styles.listElement}>Расходы по благоустройству территории;</li>
              <li className={styles.listElement}>
                Расходы по замене ключей, замков, мастер-ключей и т. д. (в случае их хищения).
              </li>
            </ul>
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion
        sx={{
          marginBottom: '20px',
          borderRadius: '10px',
          '&:before': {
            display: 'none',
          },
        }}
      >
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls='panel3-content'
          id='panel3-header'
        >
          <Typography variant='body1' fontWeight='medium'>
            Что является страховым случаем?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' sx={{ mb: 2 }}>
            Страховым случаем является утрата, гибель или повреждение застрахованного имущества в
            результате:
          </Typography>
          <ul className={styles.bulletList}>
            <li className={styles.listElement}>пожара;</li>
            <li className={styles.listElement}>затопление.</li>
          </ul>
        </AccordionDetails>
      </Accordion>
      <Accordion
        sx={{
          borderRadius: '10px',
          '&:before': {
            display: 'none',
          },
        }}
      >
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls='panel3-content'
          id='panel3-header'
        >
          <Typography variant='body1' fontWeight='medium'>
            Что делать при наступлении страхового случая?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <ul className={styles.bulletList}>
            <li className={styles.listElement}>
              Незамедлительно, но в любом случае не позднее З (трех) суток, считая с дня, когда
              стало известно или должно было стать известно о наступлении события, уведомить СК «My
              Care» о случившемся событии по электронной почте mycare@mail.ru или посредством
              обращения в личный кабинет Страховщика, указав при этом всю известную информацию об
              обстоятельствах наступления страхового события (время, место, предполагаемые причины,
              характер повреждений предполагаемый размер убытка и т.д.) с последующим направлением
              Уведомления о событии с признаками страхового случая в письменной форме.
            </li>
            <li className={styles.listElement}>
              <div>
                Принять всевозможные разумные и доступные в сложившихся обстоятельствах меры:
              </div>
              <ul className={styles.bulletList}>
                <li className={styles.listElement}>
                  по спасению и сохранению застрахованного/пострадавшего имущества, в том числе
                  обеспечить охрану поврежденного имущества;
                </li>
                <li className={styles.listElement}>
                  по предотвращению дальнейшего повреждения имущества и устранению причин,
                  способствующих возникновению дополнительного ущерба.
                </li>
              </ul>
            </li>
            <li className={styles.listElement}>
              Заявить о происшествии в соответствующие государственные или иные организации, в чью
              компетенцию входит расследование наступившего события, и получить от них все
              необходимые документы, подтверждающие факт наступления и причины ущерба (органы
              внутренних дел, органы пожарного надзора, аварийные службы и др.).
            </li>
            <li className={styles.listElement}>
              <div>
                Сохранить поврежденный объект в неизменном виде до его осмотра представителями СК
                «My Care», кроме случаев, когда выполнение этих мероприятий продиктовано:
              </div>
              <ul className={styles.bulletList}>
                <li className={styles.listElement}>соображениями обеспечения безопасности;</li>
                <li className={styles.listElement}>уменьшением размера ущерба.</li>
              </ul>
            </li>
            <li className={styles.listElement}>
              Представить Страховщику или его представителю возможность проводить осмотр и/или
              обследование поврежденного имущества, а также расследование в отношении причин и
              размера ущерба.
            </li>
            <li className={styles.listElement}>
              Зафиксировать состояние поврежденного имущества путем фото и/или видео съемки для
              дальнейшего предоставления фото и/или видео материалов в СК «My Care».
            </li>
          </ul>
        </AccordionDetails>
      </Accordion>
    </Box>
  );
};

export default memo(ComercialPropertyQuestions);
