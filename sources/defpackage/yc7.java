package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yc7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public yc7(j57 j57Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ah7 ah7Var, pj7 pj7Var) {
        this.a = (byte) 19;
        this.c = j57Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ah7Var;
        this.f = pj7Var;
    }

    private final void a() {
        ug9 ug9Var;
        ug9 ug9Var2;
        b61 b61Var;
        yg9 yg9Var = (yg9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        js1 js1Var = yg9Var.h1;
        if ((js1Var.getCurrentView() instanceof xg9) && (b61Var = ((xg9) js1Var.getCurrentView()).s) != null) {
            b61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    ah7.s1(yg9Var.a).n0(false);
                    ug9 ug9Var3 = yg9Var.q1;
                    if (ug9Var3 != null) {
                        ug9Var3.g();
                        yg9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (ug9Var2 = yg9Var.q1) != null) {
                    ug9Var2.e();
                    yg9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            js1Var.D(js1Var.b + 1);
            xg9 xg9Var = (xg9) js1Var.getViewPages()[1];
            if (xg9Var != null) {
                qfc qfcVar = xg9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    xg9Var.b = null;
                    xg9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    xg9Var.d = null;
                    qfcVar.g3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    xg9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    xg9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    xg9Var.c = null;
                    xg9Var.d = null;
                    qfcVar.g3.O(false);
                }
                if (charSequence != null) {
                    hp0 hp0Var = xg9Var.h;
                    ((TextView) hp0Var.b).setText(charSequence);
                    ((TextView) hp0Var.b).getText();
                    hp0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(120.0f), Integer.MIN_VALUE));
                    if (qfcVar != null) {
                        qfcVar.g3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!yg9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = yg9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = cw1.Hd;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (vh3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    S.presentFragment(new cw1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                ug9 ug9Var4 = yg9Var.q1;
                if (ug9Var4 != null) {
                    ug9Var4.j();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (ug9Var = yg9Var.q1) != null) {
                ug9Var.e();
            }
            yg9Var.dismiss();
        }
    }

    private final void b() {
        xy9 xy9Var = (xy9) this.b;
        ArrayList arrayList = (ArrayList) this.f;
        bm6 bm6Var = (bm6) this.h;
        ArrayList arrayList2 = xy9Var.c;
        ArrayList arrayList3 = xy9Var.i;
        int i = xy9Var.a;
        ah7.s1(i).k4((ArrayList) this.c, true);
        ah7.s1(i).d4((ArrayList) this.d, true);
        em.g(i).d((ArrayList) this.e);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xy9Var.i(((Long) arrayList.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < bm6Var.m(); i3++) {
            long j = bm6Var.j(i3);
            u87 u87Var = new u87(xy9Var.a, (TLRPC.Message) bm6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                wy9 wy9Var = (wy9) arrayList3.get(i4);
                if (wy9Var.a == j) {
                    wy9Var.c = u87Var.f1();
                    wy9Var.d = u87Var;
                }
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                wy9 wy9Var2 = (wy9) arrayList2.get(i5);
                if (wy9Var2.a == j) {
                    wy9Var2.c = u87Var.f1();
                    wy9Var2.d = u87Var;
                }
            }
        }
        xy9Var.k();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc7.run():void");
    }

    public yc7(pw0 pw0Var, File file, qd qdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = pw0Var;
        this.f = file;
        this.c = qdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public yc7(b68 b68Var, TLRPC.TL_error tL_error, String str, i58 i58Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = b68Var;
        this.c = tL_error;
        this.h = str;
        this.d = i58Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public yc7(File file, File file2, boolean[] zArr, qic qicVar, qd qdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = qicVar;
        this.e = qdVar;
        this.h = zArr2;
    }

    public yc7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public yc7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public yc7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public yc7(Runnable[] runnableArr, boolean[] zArr, oo3 oo3Var, q8c q8cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = oo3Var;
        this.e = q8cVar;
        this.h = str;
        this.f = jArr;
    }
}
