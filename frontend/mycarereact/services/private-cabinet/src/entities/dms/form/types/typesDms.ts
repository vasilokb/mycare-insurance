import z from 'zod';
import { schemeAuto } from '../validation/schemeDms';

export type TDmsForm = z.infer<typeof schemeAuto>;
