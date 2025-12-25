interface IconProps extends React.SVGProps<SVGSVGElement> {
  color?: string;
  width?: string;
  height?: string;
}
export const PayoutsIcon = ({
  color = 'currentColor',
  width = '100%',
  height = '100%',
  ...props
}: IconProps) => (
  <svg
    xmlns='http://www.w3.org/2000/svg'
    viewBox='0 0 36 36'
    fill='none'
    width={width}
    height={height}
    {...props}
  >
    <path
      d='M12 22.5H19.5M12 16.5H19.5C20.2956 16.5 21.0587 16.1839 21.6213 15.6213C22.1839 15.0587 22.5 14.2956 22.5 13.5C22.5 12.7044 22.1839 11.9413 21.6213 11.3787C21.0587 10.8161 20.2956 10.5 19.5 10.5H15V25.5M6 3V33L9 31.5L12 33L15 31.5L18 33L21 31.5L24 33L27 31.5L30 33V3L27 4.5L24 3L21 4.5L18 3L15 4.5L12 3L9 4.5L6 3Z'
      stroke={color}
      strokeWidth='2.5'
      strokeLinecap='round'
      strokeLinejoin='round'
    />
  </svg>
);

export default PayoutsIcon;

