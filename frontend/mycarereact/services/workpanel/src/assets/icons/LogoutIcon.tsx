interface IconProps extends React.SVGProps<SVGSVGElement> {
  color?: string;
  width?: string;
  height?: string;
}
export const LogoutIcon = ({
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
      d='M13.5 31.5H7.5C6.70435 31.5 5.94129 31.1839 5.37868 30.6213C4.81607 30.0587 4.5 29.2956 4.5 28.5V7.5C4.5 6.70435 4.81607 5.94129 5.37868 5.37868C5.94129 4.81607 6.70435 4.5 7.5 4.5L13.5 4.5M24 25.5L31.5 18M31.5 18L24 10.5M31.5 18H13.5'
      stroke='#606A7D'
      strokeWidth='2.5'
      strokeLinecap='round'
      strokeLinejoin='round'
    />
  </svg>
);

export default LogoutIcon;

