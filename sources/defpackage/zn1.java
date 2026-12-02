package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zn1 implements RequestDelegate {
    public final byte a;
    public final bw1 b;

    public zn1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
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
                                bw1Var2.G5 = 0;
                                if (tLObject2 == null && bw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var2.Da, bw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = pf6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = pf6.M0(2131751228, null);
                                    alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                                    bw1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.N1(null, null, false);
                                        bw1Var2.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b41.a(bw1Var3)) {
                                            b41 b0 = b41.b0(bw1Var3);
                                            if (!bw1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                        return;
                                    }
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
                ol.d3(new Runnable() {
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
                                bw1Var2.G5 = 0;
                                if (tLObject2 == null && bw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var2.Da, bw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = pf6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = pf6.M0(2131751228, null);
                                    alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                                    bw1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.N1(null, null, false);
                                        bw1Var2.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b41.a(bw1Var3)) {
                                            b41 b0 = b41.b0(bw1Var3);
                                            if (!bw1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                        return;
                                    }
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
                    bw1Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                ol.d3(new Runnable() {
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
                                bw1Var2.G5 = 0;
                                if (tLObject2 == null && bw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var2.Da, bw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = pf6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = pf6.M0(2131751228, null);
                                    alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                                    bw1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.N1(null, null, false);
                                        bw1Var2.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b41.a(bw1Var3)) {
                                            b41 b0 = b41.b0(bw1Var3);
                                            if (!bw1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                        return;
                                    }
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
                ol.d3(new Runnable() {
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
                                bw1Var2.G5 = 0;
                                if (tLObject2 == null && bw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var2.Da, bw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = pf6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = pf6.M0(2131751228, null);
                                    alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                                    bw1Var2.showDialog(alertDialog$Builder.a);
                                    ns1 ns1Var = bw1Var2.a0;
                                    if (ns1Var != null) {
                                        ns1Var.N1(null, null, false);
                                        bw1Var2.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                bw1 bw1Var3 = bw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (b41.a(bw1Var3)) {
                                            b41 b0 = b41.b0(bw1Var3);
                                            if (!bw1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                        return;
                                    }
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
