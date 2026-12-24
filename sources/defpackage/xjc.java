package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xjc implements RequestDelegate {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public xjc(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.u0();
                                if (tLObject2 instanceof TL_account.resetPasswordOk) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(wi6.M0(2131747424, null), null);
                                    String M0 = wi6.M0(2131745682, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.M0(2131745656, null);
                                    twoStepVerificationActivity2.showDialog(deVar, new qk8(twoStepVerificationActivity2, (byte) 14));
                                    return;
                                } else if (tLObject2 instanceof TL_account.resetPasswordRequestedWait) {
                                    twoStepVerificationActivity2.E.pending_reset_date = ((TL_account.resetPasswordRequestedWait) tLObject2).until_date;
                                    twoStepVerificationActivity2.E0();
                                    return;
                                } else if (tLObject2 instanceof TL_account.resetPasswordFailedWait) {
                                    int currentTime = ((TL_account.resetPasswordFailedWait) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                    if (currentTime > 86400) {
                                        G = wi6.G(currentTime / 86400, "Days", new Object[0]);
                                    } else if (currentTime > 3600) {
                                        G = wi6.G(currentTime / 86400, "Hours", new Object[0]);
                                    } else if (currentTime > 60) {
                                        G = wi6.G(currentTime / 60, "Minutes", new Object[0]);
                                    } else {
                                        G = wi6.G(Math.max(1, currentTime), "Seconds", new Object[0]);
                                    }
                                    twoStepVerificationActivity2.C0(wi6.M0(2131745682, null), wi6.a0("ResetPasswordWait", null, 2131745681, G));
                                    return;
                                } else {
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    twoStepVerificationActivity2.E.pending_reset_date = 0;
                                    twoStepVerificationActivity2.E0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.m0(tLObject2, tL_error2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                return;
                            default:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 2:
                twoStepVerificationActivity.getClass();
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.m0(tLObject2, tL_error2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                return;
                            default:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 3:
                twoStepVerificationActivity.getClass();
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.m0(tLObject2, tL_error2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                return;
                            default:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 4:
                twoStepVerificationActivity.getClass();
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.m0(tLObject2, tL_error2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                return;
                            default:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 5:
                twoStepVerificationActivity.getClass();
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.m0(tLObject2, tL_error2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                return;
                            default:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.u0();
                                if (tLObject2 instanceof TL_account.resetPasswordOk) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(wi6.M0(2131747424, null), null);
                                    String M0 = wi6.M0(2131745682, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.M0(2131745656, null);
                                    twoStepVerificationActivity2.showDialog(deVar, new qk8(twoStepVerificationActivity2, (byte) 14));
                                    return;
                                } else if (tLObject2 instanceof TL_account.resetPasswordRequestedWait) {
                                    twoStepVerificationActivity2.E.pending_reset_date = ((TL_account.resetPasswordRequestedWait) tLObject2).until_date;
                                    twoStepVerificationActivity2.E0();
                                    return;
                                } else if (tLObject2 instanceof TL_account.resetPasswordFailedWait) {
                                    int currentTime = ((TL_account.resetPasswordFailedWait) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                    if (currentTime > 86400) {
                                        G = wi6.G(currentTime / 86400, "Days", new Object[0]);
                                    } else if (currentTime > 3600) {
                                        G = wi6.G(currentTime / 86400, "Hours", new Object[0]);
                                    } else if (currentTime > 60) {
                                        G = wi6.G(currentTime / 60, "Minutes", new Object[0]);
                                    } else {
                                        G = wi6.G(Math.max(1, currentTime), "Seconds", new Object[0]);
                                    }
                                    twoStepVerificationActivity2.C0(wi6.M0(2131745682, null), wi6.a0("ResetPasswordWait", null, 2131745681, G));
                                    return;
                                } else {
                                    return;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    twoStepVerificationActivity2.E.pending_reset_date = 0;
                                    twoStepVerificationActivity2.E0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
