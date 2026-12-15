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
public final class zf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public zf7(p77 p77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, lj7 lj7Var, zl7 zl7Var) {
        this.a = (byte) 19;
        this.c = p77Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = lj7Var;
        this.f = zl7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        su7 su7Var = (su7) this.b;
        ou7 ou7Var = (ou7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        su7Var.g.remove(ou7Var);
        if (!ou7Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                ps9.r(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    su7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = ou7Var.b[i];
                if (ou7Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    su7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        qu7 b = qu7.b(su7Var.a);
                        String str4 = (String) su7Var.c.get(su7.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        pu7 pu7Var = b.f;
                        if (pu7Var != null) {
                            bm.r(pu7Var);
                        }
                        pu7 pu7Var2 = new pu7(b, (byte) 0);
                        b.f = pu7Var2;
                        bm.g3(pu7Var2, 2000L);
                    } else {
                        su7Var.f.add(str3);
                    }
                    su7Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        kk9 kk9Var;
        kk9 kk9Var2;
        o61 o61Var;
        ok9 ok9Var = (ok9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        rs1 rs1Var = ok9Var.h1;
        if ((rs1Var.getCurrentView() instanceof nk9) && (o61Var = ((nk9) rs1Var.getCurrentView()).s) != null) {
            o61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    lj7.s1(ok9Var.a).n0(false);
                    kk9 kk9Var3 = ok9Var.q1;
                    if (kk9Var3 != null) {
                        kk9Var3.g();
                        ok9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (kk9Var2 = ok9Var.q1) != null) {
                    kk9Var2.d();
                    ok9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            rs1Var.E(rs1Var.b + 1);
            nk9 nk9Var = (nk9) rs1Var.getViewPages()[1];
            if (nk9Var != null) {
                wjc wjcVar = nk9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    nk9Var.b = null;
                    nk9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    nk9Var.d = null;
                    wjcVar.h3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    nk9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    nk9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    nk9Var.c = null;
                    nk9Var.d = null;
                    wjcVar.h3.O(false);
                }
                if (charSequence != null) {
                    sp0 sp0Var = nk9Var.h;
                    ((TextView) sp0Var.b).setText(charSequence);
                    ((TextView) sp0Var.b).getText();
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), Integer.MIN_VALUE));
                    if (wjcVar != null) {
                        wjcVar.h3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!ok9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = ok9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = gw1.Pd;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (si3.D(j)) {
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
                kk9 kk9Var4 = ok9Var.q1;
                if (kk9Var4 != null) {
                    kk9Var4.k();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (kk9Var = ok9Var.q1) != null) {
                kk9Var.d();
            }
            ok9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zf7.run():void");
    }

    public zf7(zw0 zw0Var, File file, de deVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = zw0Var;
        this.f = file;
        this.c = deVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public zf7(r98 r98Var, TLRPC.TL_error tL_error, String str, x88 x88Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = r98Var;
        this.c = tL_error;
        this.h = str;
        this.d = x88Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public zf7(File file, File file2, boolean[] zArr, xmc xmcVar, de deVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = xmcVar;
        this.e = deVar;
        this.h = zArr2;
    }

    public zf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public zf7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public zf7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public zf7(Runnable[] runnableArr, boolean[] zArr, lp3 lp3Var, ycc yccVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = lp3Var;
        this.e = yccVar;
        this.h = str;
        this.f = jArr;
    }
}
