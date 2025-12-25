import z from 'zod';

export const schema = z.object({
  blockUserBool: z.boolean().optional(),
  reason: z.string({ required_error: 'Заполните поле' }).min(1, 'Заполните поле'),
  selectBlock: z.string({ required_error: 'Заполните поле' }),
});

//export type Schema = z.infer<typeof schema>;
