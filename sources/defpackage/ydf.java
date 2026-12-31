package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ydf implements RequestDelegate {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public ydf(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.A0();
                                if (tLObject2 instanceof ted) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(rf6.M0(2131747363, null), null);
                                    String M0 = rf6.M0(2131745621, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.M0(2131745595, null);
                                    twoStepVerificationActivity2.showDialog(bfVar, new of8(twoStepVerificationActivity2, (byte) 14));
                                    return;
                                } else if (tLObject2 instanceof ued) {
                                    twoStepVerificationActivity2.H.pending_reset_date = ((ued) tLObject2).until_date;
                                    twoStepVerificationActivity2.L0();
                                    return;
                                } else if (tLObject2 instanceof sed) {
                                    int currentTime = ((sed) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                    if (currentTime > 86400) {
                                        G = rf6.G(currentTime / 86400, "Days", new Object[0]);
                                    } else if (currentTime > 3600) {
                                        G = rf6.G(currentTime / 86400, "Hours", new Object[0]);
                                    } else if (currentTime > 60) {
                                        G = rf6.G(currentTime / 60, "Minutes", new Object[0]);
                                    } else {
                                        G = rf6.G(Math.max(1, currentTime), "Seconds", new Object[0]);
                                    }
                                    twoStepVerificationActivity2.J0(rf6.M0(2131745621, null), rf6.a0("ResetPasswordWait", null, 2131745620, G));
                                    return;
                                } else {
                                    return;
                                }
                            default:
                                if (loa.d(flb.boolTrue, tLObject2)) {
                                    twoStepVerificationActivity2.H.pending_reset_date = 0;
                                    twoStepVerificationActivity2.L0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.t0(jxbVar2, tLObject2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.p0(jxbVar2, tLObject2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.n0(jxbVar2, tLObject2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.w0(jxbVar2, tLObject2);
                                return;
                            default:
                                twoStepVerificationActivity2.o0(jxbVar2, tLObject2);
                                return;
                        }
                    }
                });
                return;
            case 2:
                twoStepVerificationActivity.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.t0(jxbVar2, tLObject2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.p0(jxbVar2, tLObject2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.n0(jxbVar2, tLObject2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.w0(jxbVar2, tLObject2);
                                return;
                            default:
                                twoStepVerificationActivity2.o0(jxbVar2, tLObject2);
                                return;
                        }
                    }
                });
                return;
            case 3:
                twoStepVerificationActivity.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.t0(jxbVar2, tLObject2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.p0(jxbVar2, tLObject2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.n0(jxbVar2, tLObject2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.w0(jxbVar2, tLObject2);
                                return;
                            default:
                                twoStepVerificationActivity2.o0(jxbVar2, tLObject2);
                                return;
                        }
                    }
                });
                return;
            case 4:
                twoStepVerificationActivity.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.t0(jxbVar2, tLObject2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.p0(jxbVar2, tLObject2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.n0(jxbVar2, tLObject2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.w0(jxbVar2, tLObject2);
                                return;
                            default:
                                twoStepVerificationActivity2.o0(jxbVar2, tLObject2);
                                return;
                        }
                    }
                });
                return;
            case 5:
                twoStepVerificationActivity.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.t0(jxbVar2, tLObject2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.p0(jxbVar2, tLObject2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.n0(jxbVar2, tLObject2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.w0(jxbVar2, tLObject2);
                                return;
                            default:
                                twoStepVerificationActivity2.o0(jxbVar2, tLObject2);
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.A0();
                                if (tLObject2 instanceof ted) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(rf6.M0(2131747363, null), null);
                                    String M0 = rf6.M0(2131745621, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.M0(2131745595, null);
                                    twoStepVerificationActivity2.showDialog(bfVar, new of8(twoStepVerificationActivity2, (byte) 14));
                                    return;
                                } else if (tLObject2 instanceof ued) {
                                    twoStepVerificationActivity2.H.pending_reset_date = ((ued) tLObject2).until_date;
                                    twoStepVerificationActivity2.L0();
                                    return;
                                } else if (tLObject2 instanceof sed) {
                                    int currentTime = ((sed) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                    if (currentTime > 86400) {
                                        G = rf6.G(currentTime / 86400, "Days", new Object[0]);
                                    } else if (currentTime > 3600) {
                                        G = rf6.G(currentTime / 86400, "Hours", new Object[0]);
                                    } else if (currentTime > 60) {
                                        G = rf6.G(currentTime / 60, "Minutes", new Object[0]);
                                    } else {
                                        G = rf6.G(Math.max(1, currentTime), "Seconds", new Object[0]);
                                    }
                                    twoStepVerificationActivity2.J0(rf6.M0(2131745621, null), rf6.a0("ResetPasswordWait", null, 2131745620, G));
                                    return;
                                } else {
                                    return;
                                }
                            default:
                                if (loa.d(flb.boolTrue, tLObject2)) {
                                    twoStepVerificationActivity2.H.pending_reset_date = 0;
                                    twoStepVerificationActivity2.L0();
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
