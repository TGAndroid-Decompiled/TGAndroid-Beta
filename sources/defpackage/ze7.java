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
public final class ze7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ze7(r67 r67Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, li7 li7Var, zk7 zk7Var) {
        this.a = (byte) 19;
        this.c = r67Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = li7Var;
        this.f = zk7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        tt7 tt7Var = (tt7) this.b;
        pt7 pt7Var = (pt7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        tt7Var.g.remove(pt7Var);
        if (!pt7Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                gp9.s(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    tt7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = pt7Var.b[i];
                if (pt7Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    tt7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        rt7 b = rt7.b(tt7Var.a);
                        String str4 = (String) tt7Var.c.get(tt7.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        qt7 qt7Var = b.f;
                        if (qt7Var != null) {
                            am.r(qt7Var);
                        }
                        qt7 qt7Var2 = new qt7(b, (byte) 0);
                        b.f = qt7Var2;
                        am.g3(qt7Var2, 2000L);
                    } else {
                        tt7Var.f.add(str3);
                    }
                    tt7Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        fj9 fj9Var;
        fj9 fj9Var2;
        l61 l61Var;
        kj9 kj9Var = (kj9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        rs1 rs1Var = kj9Var.h1;
        if ((rs1Var.getCurrentView() instanceof jj9) && (l61Var = ((jj9) rs1Var.getCurrentView()).s) != null) {
            l61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    li7.s1(kj9Var.a).n0(false);
                    fj9 fj9Var3 = kj9Var.q1;
                    if (fj9Var3 != null) {
                        fj9Var3.f();
                        kj9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (fj9Var2 = kj9Var.q1) != null) {
                    fj9Var2.d();
                    kj9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            rs1Var.C(rs1Var.b + 1);
            jj9 jj9Var = (jj9) rs1Var.getViewPages()[1];
            if (jj9Var != null) {
                whc whcVar = jj9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    jj9Var.b = null;
                    jj9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    jj9Var.d = null;
                    whcVar.h3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    jj9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    jj9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    jj9Var.c = null;
                    jj9Var.d = null;
                    whcVar.h3.O(false);
                }
                if (charSequence != null) {
                    sp0 sp0Var = jj9Var.h;
                    ((TextView) sp0Var.b).setText(charSequence);
                    ((TextView) sp0Var.b).getText();
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(am.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(120.0f), Integer.MIN_VALUE));
                    if (whcVar != null) {
                        whcVar.h3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!kj9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = kj9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = hw1.Qd;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (fi3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    S.presentFragment(new hw1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                fj9 fj9Var4 = kj9Var.q1;
                if (fj9Var4 != null) {
                    fj9Var4.j();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (fj9Var = kj9Var.q1) != null) {
                fj9Var.d();
            }
            kj9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ze7.run():void");
    }

    public ze7(zw0 zw0Var, File file, ce ceVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = zw0Var;
        this.f = file;
        this.c = ceVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public ze7(m88 m88Var, TLRPC.TL_error tL_error, String str, t78 t78Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = m88Var;
        this.c = tL_error;
        this.h = str;
        this.d = t78Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public ze7(File file, File file2, boolean[] zArr, xkc xkcVar, ce ceVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = xkcVar;
        this.e = ceVar;
        this.h = zArr2;
    }

    public ze7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public ze7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public ze7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ze7(Runnable[] runnableArr, boolean[] zArr, wo3 wo3Var, yac yacVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = wo3Var;
        this.e = yacVar;
        this.h = str;
        this.f = jArr;
    }
}
