package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class x2b implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final vsb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public x2b(o51 o51Var, int i, TL_stars.StarsSubscription starsSubscription, yx0[] yx0VarArr, long j, Activity activity, vsb vsbVar, boolean z, String str) {
        this.f = o51Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = yx0VarArr;
        this.e = j;
        this.r = activity;
        this.d = vsbVar;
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
                o51 o51Var = (o51) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                yx0[] yx0VarArr = (yx0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!o51Var.R) {
                    int i2 = this.b;
                    f2b v = f2b.v(i2, false);
                    long j = this.e;
                    hz hzVar = new hz(o51Var, starsSubscription, i2, yx0VarArr, j, (byte) 12);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new y3b(activity, this.d, j2, i, str2, hzVar, j).show();
                        return;
                    }
                    hzVar.run();
                    return;
                }
                return;
            default:
                z4b z4bVar = (z4b) callback;
                z77 z77Var = (z77) obj3;
                ov1 ov1Var = (ov1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!z4bVar.J1) {
                    long value = z4bVar.o1.getValue();
                    if ((z4bVar.H1 != null || (z77Var != null && ov1Var != null)) && z4bVar.N1 == null) {
                        int i3 = this.b;
                        if (fg7.s1(i3).x2()) {
                            i5.b(i3);
                            return;
                        }
                        f2b v2 = f2b.v(i3, false);
                        od7 od7Var = new od7(z4bVar, value, v2, z77Var, ov1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            vsb vsbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new y3b(context, vsbVar, value, 17, bh3.r(i3, j3), od7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new y3b(context, vsbVar, value, 5, str, od7Var, j3).show();
                            return;
                        }
                        od7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public x2b(z4b z4bVar, z77 z77Var, ov1 ov1Var, int i, boolean z, Context context, vsb vsbVar, long j, TLRPC.Chat chat) {
        this.f = z4bVar;
        this.h = z77Var;
        this.n = ov1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = vsbVar;
        this.e = j;
        this.s = chat;
    }
}
