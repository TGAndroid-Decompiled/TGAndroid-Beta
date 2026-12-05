package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class yn1 implements RequestDelegate {
    public final byte a;
    public final bw1 b;

    public yn1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                bw1Var.n9(tLObject);
                                return;
                            case 1:
                                bw1 bw1Var2 = bw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(bw1Var2)) {
                                            c41 b0 = c41.b0(bw1Var2);
                                            if (!bw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                bw1Var3.G5 = 0;
                                if (tLObject3 == null && bw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var3.Da, bw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131751228, null);
                                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                    bw1Var3.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var3.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M1(null, null, false);
                                        bw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                bw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                bw1Var.n9(tLObject);
                                return;
                            case 1:
                                bw1 bw1Var2 = bw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(bw1Var2)) {
                                            c41 b0 = c41.b0(bw1Var2);
                                            if (!bw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                bw1Var3.G5 = 0;
                                if (tLObject3 == null && bw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var3.Da, bw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131751228, null);
                                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                    bw1Var3.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var3.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M1(null, null, false);
                                        bw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                bw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    bw1Var.getClass();
                    return;
                } else {
                    bw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                bw1Var.n9(tLObject);
                                return;
                            case 1:
                                bw1 bw1Var2 = bw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(bw1Var2)) {
                                            c41 b0 = c41.b0(bw1Var2);
                                            if (!bw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                bw1Var3.G5 = 0;
                                if (tLObject3 == null && bw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var3.Da, bw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131751228, null);
                                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                    bw1Var3.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var3.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M1(null, null, false);
                                        bw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                bw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                bw1Var.D8(tLObject);
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                bw1Var.n9(tLObject);
                                return;
                            case 1:
                                bw1 bw1Var2 = bw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(bw1Var2)) {
                                            c41 b0 = c41.b0(bw1Var2);
                                            if (!bw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                bw1Var3.G5 = 0;
                                if (tLObject3 == null && bw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var3.Da, bw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131751228, null);
                                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                    bw1Var3.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var3.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M1(null, null, false);
                                        bw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                bw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
