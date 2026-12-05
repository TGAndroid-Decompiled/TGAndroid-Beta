package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zec implements Runnable {
    public final byte a;
    public final efc b;
    public final TLRPC.TL_error c;

    public zec(efc efcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = efcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        efc efcVar = this.b;
        switch (b) {
            case 0:
                efcVar.B0();
                if (tL_error == null) {
                    efcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(efcVar.getParentActivity());
                    alertDialog$Builder.j(ag6.M0(2131747505, null), new vec(efcVar, (byte) 3));
                    String M0 = ag6.M0(2131747110, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.U = M0;
                    qdVar.S = ag6.M0(2131743527, null);
                    Dialog showDialog = efcVar.showDialog(qdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = ag6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = ag6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    efcVar.L0(ag6.M0(2131743527, null), ag6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    efcVar.L0(ag6.M0(2131743527, null), tL_error.text);
                    return;
                }
            case 1:
                efcVar.B0();
                if (tL_error == null) {
                    if (efcVar.getParentActivity() != null) {
                        efcVar.l0(new uec(efcVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    efcVar.D0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = ag6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = ag6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    efcVar.L0(ag6.M0(2131689472, null), ag6.a0("FloodWaitTime", null, 2131750638, G2));
                    return;
                } else {
                    efcVar.L0(ag6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                efcVar.w0(tL_error);
                return;
            default:
                efcVar.r0(tL_error);
                return;
        }
    }
}
