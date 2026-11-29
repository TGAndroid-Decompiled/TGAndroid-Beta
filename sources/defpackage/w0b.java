package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class w0b implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final wqb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public w0b(c61 c61Var, int i, TL_stars.StarsSubscription starsSubscription, my0[] my0VarArr, long j, Activity activity, wqb wqbVar, boolean z, String str) {
        this.f = c61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = my0VarArr;
        this.e = j;
        this.r = activity;
        this.d = wqbVar;
        this.c = z;
        this.s = str;
    }

    @Override
    public final void onClick(View view) {
        int i;
        String str;
        byte b = this.a;
        Object obj = this.s;
        boolean z = this.c;
        Object obj2 = this.n;
        Object obj3 = this.h;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                c61 c61Var = (c61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                my0[] my0VarArr = (my0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!c61Var.R) {
                    int i2 = this.b;
                    e0b v = e0b.v(i2, false);
                    long j = this.e;
                    vz vzVar = new vz(c61Var, starsSubscription, i2, my0VarArr, j, (byte) 12);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new x1b(activity, this.d, j2, i, str2, vzVar, j).show();
                        return;
                    }
                    vzVar.run();
                    return;
                }
                return;
            default:
                y2b y2bVar = (y2b) callback;
                s67 s67Var = (s67) obj3;
                zv1 zv1Var = (zv1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!y2bVar.N1) {
                    long value = y2bVar.s1.getValue();
                    if ((y2bVar.L1 != null || (s67Var != null && zv1Var != null)) && y2bVar.R1 == null) {
                        int i3 = this.b;
                        if (ye7.t1(i3).y2()) {
                            i5.b(i3);
                            return;
                        }
                        e0b v2 = e0b.v(i3, false);
                        ic7 ic7Var = new ic7(y2bVar, value, v2, s67Var, zv1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            wqb wqbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new x1b(context, wqbVar, value, 17, fh3.r(i3, j3), ic7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new x1b(context, wqbVar, value, 5, str, ic7Var, j3).show();
                            return;
                        }
                        ic7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public w0b(y2b y2bVar, s67 s67Var, zv1 zv1Var, int i, boolean z, Context context, wqb wqbVar, long j, TLRPC.Chat chat) {
        this.f = y2bVar;
        this.h = s67Var;
        this.n = zv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = wqbVar;
        this.e = j;
        this.s = chat;
    }
}
