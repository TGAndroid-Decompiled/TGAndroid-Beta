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
public final class x85 implements View.OnClickListener {
    public final l04 a = new l04(this, (byte) 11);
    public final lb5 b;

    public x85(lb5 lb5Var) {
        this.b = lb5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        oi5 oi5Var;
        int i;
        TLObject M0;
        lb5 lb5Var = this.b;
        v85 v85Var = lb5Var.w1;
        nqc nqcVar = lb5Var.v1;
        k5 k5Var = lb5Var.n1;
        p59 p59Var = lb5Var.E2;
        if (lb5Var.T2 != null && (b = lb5Var.z3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!lb5Var.A3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    lb5Var.A3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    ed2 ed2Var = lb5Var.T2;
                    startscheduledgroupcall.call = ed2Var.h(ed2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final x85 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            x85 x85Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        ef7.s1(x85Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        ef7.s1(x85Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = lb5Var.M3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = lb5Var.z3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = lb5Var.b2;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    e0f.c(2131624123, 2131742927, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new bm0((byte) 15));
                                    return;
                                }
                                lb5Var.I1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                nqcVar.performHapticFeedback(3, 2);
                                return;
                            }
                            lb5Var.I1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            nqcVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!lb5Var.h1() && !lb5Var.F2) {
                        lb5Var.F2 = true;
                        hl.A3(nqcVar.getTextView());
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
                        p59Var.K(i4);
                        p59Var.N(i4 - 1, this.a);
                        v85Var.setAnimation(p59Var);
                        p59Var.H(i2);
                        v85Var.d();
                        if (lb5Var.z3 == 2) {
                            long B1 = a77.B1(((TLRPC.GroupCallParticipant) lb5Var.T2.d.f(a77.B1(lb5Var.u2))).peer);
                            if (ig3.D(B1)) {
                                M0 = ef7.s1(k5Var.a).X1(Long.valueOf(B1));
                            } else {
                                M0 = ef7.s1(k5Var.a).M0(Long.valueOf(-B1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            lb5Var.I1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (oi5Var = lb5Var.g2) != null) {
                oi5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            ed2 ed2Var2 = lb5Var.T2;
            togglegroupcallstartsubscription.call = ed2Var2.h(ed2Var2.a);
            TLRPC.GroupCall groupCall = lb5Var.T2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final x85 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    x85 x85Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                ef7.s1(x85Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                ef7.s1(x85Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!lb5Var.T2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            lb5Var.I1(i3, true);
        }
    }
}
