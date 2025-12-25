import { TContractPath, TInsuranceItems, TLinkItem, TOptions, TStatus, TTab } from '../types/types';
import styles from '../components/ListApplications.module.scss';
import { default as IconApproved } from '../../../pages/AdminPanel/components/Icons/IconsStatus/iconApproved.svg';
import { default as IconRejected } from '../../../pages/AdminPanel/components/Icons/IconsStatus/IconRejected.svg';
import { default as IconCanceled } from '../../../pages/AdminPanel/components/Icons/IconsStatus/iconCanceled.svg';
import { default as IconReview } from '../../../pages/AdminPanel/components/Icons/IconsStatus/iconReview.svg';
import { default as ApplicationsPayments } from '../../../pages/AdminPanel/components/Icons/IconsNav/applicationsPayments.svg';
import { default as InsuranceActs } from '../../../pages/AdminPanel/components/Icons/IconsNav/insuranceActs.svg';
import { default as Policies } from '../../../pages/AdminPanel/components/Icons/IconsNav/policies.svg';
import { default as Profile } from '../../../pages/AdminPanel/components/Icons/IconsNav/profile.svg';
import { default as PolicyApplications } from '../../../pages/AdminPanel/components/Icons/IconsNav/policyApplications.svg';
import Vacancies from '../../../pages/AdminPanel/components/Icons/IconsNav/vacancies.svg';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import TimeToLeaveIcon from '@mui/icons-material/TimeToLeave';
import HealthAndSafetyIcon from '@mui/icons-material/HealthAndSafety';
import MapsHomeWorkIcon from '@mui/icons-material/MapsHomeWork';
import LocalAirportIcon from '@mui/icons-material/LocalAirport';
import GppMaybeSharpIcon from '@mui/icons-material/GppMaybeSharp';
import AssuredWorkloadIcon from '@mui/icons-material/AssuredWorkload';
import Publish from '@mui/icons-material/Publish';
import HourglassEmpty from '@mui/icons-material/HourglassEmpty';
import LockOutlined from '@mui/icons-material/LockOutlined';
import Edit from '@mui/icons-material/Edit';

export const TRAVEL_CONTRACT_PATH: TContractPath = [
  { id: 1, path: '/admin-panel/contracts/aplication-individuals', title: 'Заявки ФЛ' },
  { id: 2, path: '/admin-panel/contracts/aplication-legal-entities', title: 'Заявки ЮЛ' },
  { id: 3, path: '/admin-panel/contracts/agreement-individuals', title: 'Договора ФЛ' },
  { id: 4, path: '/admin-panel/contracts/agreement-legal-entities', title: 'Договора ФЛ' },
];

export const PASSPORT_ITEMS: TInsuranceItems = [
  { name: 'Серия', value: '4558' },
  { name: 'Номер', value: '265644' },
  { name: 'Дата выдачи', value: '12-02-2016' },
  { name: 'Кем выдан', value: 'ОУФМС России по г. Москва' },
];

export const USER_ITEMS: TInsuranceItems = [
  { name: 'Фамилия', value: 'Иванов' },
  { name: 'Имя', value: 'Иван' },
  { name: 'Отчество', value: 'Иванович' },
  { name: 'Дата рождения', value: '12-12-1980' },
];

export const ADDRESS_ITEMS: TInsuranceItems = [
  { name: 'Страна', value: 'Россия' },
  { name: 'Регион', value: 'Москва' },
  { name: 'Город', value: 'Москва' },
  { name: 'Улица', value: 'Центральная' },
  { name: 'Номер дома', value: '5' },
  { name: 'Номер корпуса', value: '1' },
  { name: 'Номер квартиры', value: '54' },
];

export const VESSEL_ITEMS: TInsuranceItems = [
  { name: 'Модель', value: 'МИ-8' },
  { name: 'Бортовый номер', value: 'АВ-325' },
  { name: 'Год выпуска', value: '2018' },
];

export const CONTACT_ITEMS: TInsuranceItems = [
  { name: 'email', value: 'mail@mail.ru' },
  { name: 'Телефон', value: '+7-999-099-99-88' },
];

export const PROGRAM_ITEMS: TInsuranceItems = [
  { name: 'Программа страхования', value: 'Полная' },
  { name: 'Географическое положение', value: 'Пригород' },
  { name: 'Стены', value: 'Кирпич' },
  { name: 'Год постройки', value: '1992' },
];

export const COST_FLAT_ITEMS: TInsuranceItems = [
  { name: 'Местоположение', value: 'Екатеринбург' },
  { name: 'Площадь квартиры', value: '55 м²' },
  { name: 'Стоимость имущества', value: '200000 руб.' },
  { name: 'Стоимость отделки', value: '500000 руб.' },
  { name: 'Год постройки здания', value: '1969' },
  { name: 'Покрываемые риски', value: 'Пожар, кража' },
  { name: 'Периодичность оплаты', value: 'раз в 12 месяцев' },
];

export const COMPANY_ITEMS: TInsuranceItems = [
  { name: 'Полное наименование', value: `ООО 'Вектор'` },
  { name: 'Сокращенное наименование', value: 'Вектор' },
  { name: 'ИНН', value: '5001007322259' },
  { name: 'ОГРН', value: '35001007322259' },
  { name: 'КПП', value: '123456789' },
];

export const DOCUMENT_ITEMS: TInsuranceItems = [
  { name: 'Тип документа', value: 'Доверенность' },
  { name: 'Номер документа', value: 'АК12365' },
  { name: 'Дата начала действия', value: '20.03.2023' },
  { name: 'Дата окончания действия', value: '20.03.2024' },
];

export const COST_RISKS_ITEMS: TInsuranceItems = [
  { name: 'Местоположение', value: 'Екатеринбург' },
  { name: 'Тип объекта', value: 'Стройплощадка' },
  { name: 'Площадь здания, м²', value: '200' },
  { name: 'Тип риска', value: 'Базовая' },
  { name: 'Страховая сумма', value: '1500000' },
  { name: 'Сумма платежа', value: '18750' },
  { name: 'Периодичность оплаты', value: 'раз в 12 месяцев' },
];

export const CARGO_ITEMS: TInsuranceItems = [
  { name: 'Тип груза', value: 'Стандартный' },
  { name: 'Регион доставки', value: 'РФ' },
  { name: 'Стоимость груза,', value: '2000000' },
  { name: 'Тип транспорта', value: 'Воздушный' },
  { name: 'Страховая сумма, руб', value: '1500000' },
  { name: 'Сумма платежа', value: '18750' },
  { name: 'Периодичность оплаты', value: 'раз в 12 месяцев' },
];

export const STATUS: TStatus = {
  REGECTED: {
    status: 'Отклонено',
    color: ' #585252;',
    icon: <IconRejected className={styles.iconStatus} />,
  },
  APPROVED: {
    status: 'Одобрено',
    color: ' #00C749',
    icon: <IconApproved className={styles.iconStatus} />,
  },
  PENDING: {
    status: 'На рассмотрении',
    color: ' #0289C7',
    icon: <IconReview className={styles.iconStatus} />,
  },
  CANCELED: {
    status: 'Отменено',
    color: ' #B20050',
    icon: <IconCanceled className={styles.iconStatus} />,
  },
  DRAFTED: {
    status: 'Черновик',
    color: 'rgb(241, 192, 58)',
    icon: null,
  },
  PUBLISHED: {
    status: 'Опубликовано',
    color: ' #00C749',
    icon: null,
  },
  CLOSED: {
    status: 'Закрыто',
    color: ' #585252;',
    icon: null,
  },
};

export const LINKS_FOR_DRAWER: TLinkItem[] = [
  {
    text: 'Профиль',
    route: adminPanelRoutes.profilePage,
    icon: <Profile className={styles.iconNav} />,
  },
  {
    text: 'Заявки на полис ',
    route: '/policyApplications',
    icon: <PolicyApplications className={styles.iconNav} />,
  },
  {
    text: 'Полисы',
    route: adminPanelRoutes.applicationIndividuals,
    icon: <Policies className={styles.iconNav} />,
  },

  {
    text: 'Заявки на выплаты',
    route: '/applicationsPayments',
    icon: <ApplicationsPayments className={styles.iconNav} />,
  },
  {
    text: 'Страховые акты',
    route: '/insuranceActs',
    icon: <InsuranceActs className={styles.iconNav} />,
  },
  {
    text: 'Отзывы',
    route: adminPanelRoutes.reviewsPage,
    icon: <ApplicationsPayments className={styles.iconNav} />,
  },
  {
    text: 'Новости',
    route: adminPanelRoutes.newsPage,
    icon: <ApplicationsPayments className={styles.iconNav} />,
  },
  {
    text: 'Управление пользователями',
    route: adminPanelRoutes.userManagementPage,
    icon: <ApplicationsPayments className={styles.iconNav} />,
  },
  {
    text: 'Офисы',
    route: adminPanelRoutes.offices,
    icon: <ApplicationsPayments className={styles.iconNav} />,
  },
  {
    text: 'Вакансии',
    route: adminPanelRoutes.vacancies,
    icon: <Vacancies className={styles.iconNav} />,
  },
  {
    text: 'О компании',
    route: '/company',
    icon: <ApplicationsPayments className={styles.iconNav} />,
  },
];

export const SORTING_OPTIONS: TOptions[] = [
  { title: 'Сначала новые' },
  { title: 'Сначала старые' },
];
export const STATUS_OPTIONS: TOptions[] = [
  { title: 'Все' },
  { title: 'На рассмотрении' },
  { title: 'Одобрено' },
  { title: 'Отклонено' },
  { title: 'Отменено' },
];

export const PROFILE_TABS: TTab[] = [
  {
    to: 'finance',
    title: 'Финансы',
    icon: AssuredWorkloadIcon,
  },
  {
    to: 'health',
    title: 'Здоровье',
    icon: HealthAndSafetyIcon,
  },
  {
    to: 'auto',
    title: 'Авто',
    icon: TimeToLeaveIcon,
  },

  {
    to: 'risks',
    title: 'Риски',
    icon: GppMaybeSharpIcon,
    subTabs: [
      { to: 'constructionWork', label: 'Строительно-монтажные работы' },
      { to: 'cargo', label: 'Грузы' },
    ],
  },
  {
    to: 'property',
    title: 'Недвижимость',
    icon: MapsHomeWorkIcon,
    subTabs: [
      { to: 'house', label: 'Дом' },
      { to: 'apartment', label: 'Квартира' },
      { to: 'commercialAlication', label: 'Коммерческая недвижимость' },
      { to: 'buildings', label: 'Здания' },
    ],
  },
  {
    to: 'trips',
    title: 'Путешествия',
    icon: LocalAirportIcon,
    subTabs: [
      { to: 'travel', label: 'Путешествия' },
      { to: 'aviation', label: 'Авиация' },
    ],
  },
];

export const REVIEWS_TABS: TTab[] = [
  {
    to: 'moderation',
    title: 'На модерации',
    icon: HourglassEmpty,
  },
  {
    to: 'published',
    title: 'Опубликованные',
    icon: Publish,
  },
  {
    to: 'blocked',
    title: 'Заблокированные',
    icon: LockOutlined,
  },
];

export const NEWS_TABS: TTab[] = [
  {
    to: 'published',
    title: 'Опубликованные',
    icon: Publish,
  },
  {
    to: 'drafts',
    title: 'Черновики',
    icon: Edit,
  },
];

export const COLUMN_NAMES: string[] = [
  'Номер',
  'Тип операции',
  'Дата',
  'Пользователь',
  'Модератор',
  'Дата окончания блокировки',
];

export const COLUMN_NAMES_POLICIES: string[] = ['Номер заявки', 'Дата подачи', 'Клиент', 'Статус'];

export const COLUMN_NAMES_OFFICES: string[] = [
  'ID',
  'Email',
  'Название',
  'Номер телефона',
  'Город',
  'Текущий статус',
];

export const COLUMNS_OFFICES: string[] = [
  'officeId',
  'email',
  'officeName',
  'phoneNumber',
  'city',
  'officeStatus',
];

export const HEADERS_REVIEW: string[] = [
  '№',
  'Автор',
  'Оценка',
  'Дата публикации',
  'Текст',
  'Действия',
];
