package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class wp1 implements RequestDelegate {
    public final byte a;
    public final wx1 b;

    public wp1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                wx1 wx1Var2 = wx1Var;
                                TLObject tLObject2 = tLObject;
                                wx1Var2.K5 = 0;
                                if (tLObject2 == null && wx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var2.Ma, wx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131751194, null);
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    wx1Var2.showDialog(alertDialog$Builder.a);
                                    ju1 ju1Var = wx1Var2.e0;
                                    if (ju1Var != null) {
                                        ju1Var.T1(null, null, false);
                                        wx1Var2.J7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                wx1 wx1Var3 = wx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b61.a(wx1Var3)) {
                                            b61 b0 = b61.b0(wx1Var3);
                                            if (!wx1Var3.r8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                wx1Var.B8(tLObject);
                                return;
                            default:
                                wx1Var.v9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                wx1 wx1Var2 = wx1Var;
                                TLObject tLObject2 = tLObject;
                                wx1Var2.K5 = 0;
                                if (tLObject2 == null && wx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var2.Ma, wx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131751194, null);
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    wx1Var2.showDialog(alertDialog$Builder.a);
                                    ju1 ju1Var = wx1Var2.e0;
                                    if (ju1Var != null) {
                                        ju1Var.T1(null, null, false);
                                        wx1Var2.J7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                wx1 wx1Var3 = wx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b61.a(wx1Var3)) {
                                            b61 b0 = b61.b0(wx1Var3);
                                            if (!wx1Var3.r8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                wx1Var.B8(tLObject);
                                return;
                            default:
                                wx1Var.v9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    wx1Var.getClass();
                    return;
                } else {
                    wx1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                wx1 wx1Var2 = wx1Var;
                                TLObject tLObject2 = tLObject;
                                wx1Var2.K5 = 0;
                                if (tLObject2 == null && wx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var2.Ma, wx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131751194, null);
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    wx1Var2.showDialog(alertDialog$Builder.a);
                                    ju1 ju1Var = wx1Var2.e0;
                                    if (ju1Var != null) {
                                        ju1Var.T1(null, null, false);
                                        wx1Var2.J7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                wx1 wx1Var3 = wx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b61.a(wx1Var3)) {
                                            b61 b0 = b61.b0(wx1Var3);
                                            if (!wx1Var3.r8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                wx1Var.B8(tLObject);
                                return;
                            default:
                                wx1Var.v9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                wx1Var.L8(tLObject);
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                wx1 wx1Var2 = wx1Var;
                                TLObject tLObject2 = tLObject;
                                wx1Var2.K5 = 0;
                                if (tLObject2 == null && wx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var2.Ma, wx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131751194, null);
                                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                    wx1Var2.showDialog(alertDialog$Builder.a);
                                    ju1 ju1Var = wx1Var2.e0;
                                    if (ju1Var != null) {
                                        ju1Var.T1(null, null, false);
                                        wx1Var2.J7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                wx1 wx1Var3 = wx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b61.a(wx1Var3)) {
                                            b61 b0 = b61.b0(wx1Var3);
                                            if (!wx1Var3.r8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                wx1Var.B8(tLObject);
                                return;
                            default:
                                wx1Var.v9(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
