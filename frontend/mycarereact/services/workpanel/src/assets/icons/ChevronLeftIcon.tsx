interface IconProps extends React.SVGProps<SVGSVGElement> {
  color?: string;
  width?: string;
  height?: string;
}
export const ChevronLeftIcon = ({
  color = 'currentColor',
  width = '100%',
  height = '100%',
  ...props
}: IconProps) => (
  <svg
    xmlns='http://www.w3.org/2000/svg'
    viewBox='0 0 50 50'
    fill='none'
    width={width}
    height={height}
    {...props}
  >
    <path
      d='M31.25 37.5L18.75 25L31.25 12.5'
      stroke='#606A7D'
      strokeWidth='2'
      strokeLinecap='round'
      strokeLinejoin='round'
    />
  </svg>
);

export default ChevronLeftIcon;

