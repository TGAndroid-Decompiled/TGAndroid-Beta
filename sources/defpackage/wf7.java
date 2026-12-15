package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public wf7(m77 m77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ij7 ij7Var, wl7 wl7Var) {
        this.a = (byte) 19;
        this.c = m77Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ij7Var;
        this.f = wl7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        pu7 pu7Var = (pu7) this.b;
        lu7 lu7Var = (lu7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        pu7Var.g.remove(lu7Var);
        if (!lu7Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                ms9.r(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    pu7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = lu7Var.b[i];
                if (lu7Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    pu7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        nu7 b = nu7.b(pu7Var.a);
                        String str4 = (String) pu7Var.c.get(pu7.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        mu7 mu7Var = b.f;
                        if (mu7Var != null) {
                            bm.r(mu7Var);
                        }
                        mu7 mu7Var2 = new mu7(b, (byte) 0);
                        b.f = mu7Var2;
                        bm.g3(mu7Var2, 2000L);
                    } else {
                        pu7Var.f.add(str3);
                    }
                    pu7Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        hk9 hk9Var;
        hk9 hk9Var2;
        o61 o61Var;
        lk9 lk9Var = (lk9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        rs1 rs1Var = lk9Var.h1;
        if ((rs1Var.getCurrentView() instanceof kk9) && (o61Var = ((kk9) rs1Var.getCurrentView()).s) != null) {
            o61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    ij7.s1(lk9Var.a).n0(false);
                    hk9 hk9Var3 = lk9Var.q1;
                    if (hk9Var3 != null) {
                        hk9Var3.g();
                        lk9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (hk9Var2 = lk9Var.q1) != null) {
                    hk9Var2.d();
                    lk9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            rs1Var.E(rs1Var.b + 1);
            kk9 kk9Var = (kk9) rs1Var.getViewPages()[1];
            if (kk9Var != null) {
                pjc pjcVar = kk9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    kk9Var.b = null;
                    kk9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    kk9Var.d = null;
                    pjcVar.h3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    kk9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    kk9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    kk9Var.c = null;
                    kk9Var.d = null;
                    pjcVar.h3.O(false);
                }
                if (charSequence != null) {
                    sp0 sp0Var = kk9Var.h;
                    ((TextView) sp0Var.b).setText(charSequence);
                    ((TextView) sp0Var.b).getText();
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), Integer.MIN_VALUE));
                    if (pjcVar != null) {
                        pjcVar.h3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!lk9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = lk9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = gw1.Pd;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (ri3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    S.presentFragment(new gw1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                hk9 hk9Var4 = lk9Var.q1;
                if (hk9Var4 != null) {
                    hk9Var4.j();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (hk9Var = lk9Var.q1) != null) {
                hk9Var.d();
            }
            lk9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf7.run():void");
    }

    public wf7(zw0 zw0Var, File file, de deVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = zw0Var;
        this.f = file;
        this.c = deVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public wf7(o98 o98Var, TLRPC.TL_error tL_error, String str, u88 u88Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = o98Var;
        this.c = tL_error;
        this.h = str;
        this.d = u88Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public wf7(File file, File file2, boolean[] zArr, qmc qmcVar, de deVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = qmcVar;
        this.e = deVar;
        this.h = zArr2;
    }

    public wf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public wf7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public wf7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public wf7(Runnable[] runnableArr, boolean[] zArr, jp3 jp3Var, rcc rccVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = jp3Var;
        this.e = rccVar;
        this.h = str;
        this.f = jArr;
    }
}
