package defpackage;

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;
public final class ya5 implements View.OnClickListener {
    public final hw3 a = new hw3(this, (byte) 13);
    public final nd5 b;

    public ya5(nd5 nd5Var) {
        this.b = nd5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        pk5 pk5Var;
        int i;
        TLObject M0;
        nd5 nd5Var = this.b;
        wa5 wa5Var = nd5Var.s1;
        cuc cucVar = nd5Var.r1;
        k5 k5Var = nd5Var.j1;
        u89 u89Var = nd5Var.A2;
        if (nd5Var.P2 != null && (b = nd5Var.v3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!nd5Var.w3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    nd5Var.w3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    le2 le2Var = nd5Var.P2;
                    startscheduledgroupcall.call = le2Var.h(le2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final ya5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            ya5 ya5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        kh7.s1(ya5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        kh7.s1(ya5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            int i3 = 7;
            if (b != 7 && b != 6) {
                if (VoIPService.getSharedInstance() != null && (i = nd5Var.I3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = nd5Var.v3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = nd5Var.X1;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    d4f.c(2131624123, 2131742876, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new zm0((byte) 15));
                                    return;
                                }
                                nd5Var.C1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                cucVar.performHapticFeedback(3, 2);
                                return;
                            }
                            nd5Var.C1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            cucVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!nd5Var.b1() && !nd5Var.B2) {
                        nd5Var.B2 = true;
                        pl.B3(cucVar.getTextView());
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused3) {
                        }
                        int nextInt = Utilities.b.nextInt(100);
                        int i4 = 120;
                        if (nextInt >= 32) {
                            i2 = 240;
                            if (nextInt >= 64) {
                                i4 = 420;
                                if (nextInt >= 97) {
                                    i2 = 540;
                                    if (nextInt != 98) {
                                        i4 = 720;
                                    }
                                }
                            }
                            int i5 = i2;
                            i2 = i4;
                            i4 = i5;
                        }
                        u89Var.L(i4);
                        u89Var.O(i4 - 1, this.a);
                        wa5Var.setAnimation(u89Var);
                        u89Var.I(i2);
                        wa5Var.d();
                        if (nd5Var.v3 == 2) {
                            long C1 = e97.C1(((TLRPC.GroupCallParticipant) nd5Var.P2.d.f(e97.C1(nd5Var.q2))).peer);
                            if (uh3.D(C1)) {
                                M0 = kh7.s1(k5Var.a).X1(Long.valueOf(C1));
                            } else {
                                M0 = kh7.s1(k5Var.a).M0(Long.valueOf(-C1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            nd5Var.C1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (pk5Var = nd5Var.c2) != null) {
                pk5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            le2 le2Var2 = nd5Var.P2;
            togglegroupcallstartsubscription.call = le2Var2.h(le2Var2.a);
            TLRPC.GroupCall groupCall = nd5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final ya5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    ya5 ya5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                kh7.s1(ya5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                kh7.s1(ya5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!nd5Var.P2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            nd5Var.C1(i3, true);
        }
    }
}
