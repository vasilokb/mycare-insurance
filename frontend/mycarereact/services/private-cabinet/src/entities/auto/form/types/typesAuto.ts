import z from 'zod';
import { schemeAuto } from '../validation/schemeAuto';

export type TAutoForm = z.infer<typeof schemeAuto>;
