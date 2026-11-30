package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class w1b implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final trb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public w1b(d51 d51Var, int i, TL_stars.StarsSubscription starsSubscription, nx0[] nx0VarArr, long j, Activity activity, trb trbVar, boolean z, String str) {
        this.f = d51Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = nx0VarArr;
        this.e = j;
        this.r = activity;
        this.d = trbVar;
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
                d51 d51Var = (d51) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                nx0[] nx0VarArr = (nx0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!d51Var.R) {
                    int i2 = this.b;
                    e1b v = e1b.v(i2, false);
                    long j = this.e;
                    vy vyVar = new vy(d51Var, starsSubscription, i2, nx0VarArr, j, (byte) 12);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new x2b(activity, this.d, j2, i, str2, vyVar, j).show();
                        return;
                    }
                    vyVar.run();
                    return;
                }
                return;
            default:
                y3b y3bVar = (y3b) callback;
                a77 a77Var = (a77) obj3;
                cv1 cv1Var = (cv1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!y3bVar.N1) {
                    long value = y3bVar.s1.getValue();
                    if ((y3bVar.L1 != null || (a77Var != null && cv1Var != null)) && y3bVar.R1 == null) {
                        int i3 = this.b;
                        if (ef7.s1(i3).x2()) {
                            i5.b(i3);
                            return;
                        }
                        e1b v2 = e1b.v(i3, false);
                        nc7 nc7Var = new nc7(y3bVar, value, v2, a77Var, cv1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            trb trbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new x2b(context, trbVar, value, 17, ig3.r(i3, j3), nc7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new x2b(context, trbVar, value, 5, str, nc7Var, j3).show();
                            return;
                        }
                        nc7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public w1b(y3b y3bVar, a77 a77Var, cv1 cv1Var, int i, boolean z, Context context, trb trbVar, long j, TLRPC.Chat chat) {
        this.f = y3bVar;
        this.h = a77Var;
        this.n = cv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = trbVar;
        this.e = j;
        this.s = chat;
    }
}
