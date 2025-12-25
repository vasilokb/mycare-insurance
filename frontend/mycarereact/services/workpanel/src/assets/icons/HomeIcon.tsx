interface IconProps extends React.SVGProps<SVGSVGElement> {
  color?: string;
  width?: string;
  height?: string;
}
export const HomeIcon = ({
  color = 'currentColor',
  width = '100%',
  height = '100%',
  ...props
}: IconProps) => (
  <svg
    xmlns='http://www.w3.org/2000/svg'
    viewBox='0 0 37 37'
    fill='none'
    width={width}
    height={height}
    {...props}
  >
    <path
      d='M23 31.9992V19.9992C23 19.6014 22.842 19.2199 22.5607 18.9386C22.2794 18.6573 21.8978 18.4992 21.5 18.4992H15.5C15.1022 18.4992 14.7206 18.6573 14.4393 18.9386C14.158 19.2199 14 19.6014 14 19.9992V31.9992M5 15.4992C4.9999 15.0628 5.095 14.6317 5.27868 14.2358C5.46236 13.8399 5.7302 13.4889 6.0635 13.2072L16.5635 4.20872C17.105 3.75108 17.791 3.5 18.5 3.5C19.209 3.5 19.895 3.75108 20.4365 4.20872L30.9365 13.2072C31.2698 13.4889 31.5376 13.8399 31.7213 14.2358C31.905 14.6317 32.0001 15.0628 32 15.4992V28.9992C32 29.7949 31.6839 30.5579 31.1213 31.1205C30.5587 31.6831 29.7956 31.9992 29 31.9992H8C7.20435 31.9992 6.44129 31.6831 5.87868 31.1205C5.31607 30.5579 5 29.7949 5 28.9992V15.4992Z'
      stroke={color}
      strokeWidth='2.5'
      strokeLinecap='round'
      strokeLinejoin='round'
    />
  </svg>
);

export default HomeIcon;

