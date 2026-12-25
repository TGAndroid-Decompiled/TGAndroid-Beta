package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zqc extends tn9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public zqc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (!twoStepVerificationActivity.x && twoStepVerificationActivity.H != null) {
            return twoStepVerificationActivity.Z;
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i != twoStepVerificationActivity.O && i != twoStepVerificationActivity.R && i != twoStepVerificationActivity.Y) {
            if (i == twoStepVerificationActivity.S) {
                return 2;
            }
            if (i == twoStepVerificationActivity.U) {
                return 3;
            }
            if (i == twoStepVerificationActivity.V) {
                return 4;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3;
        int i4;
        String format;
        int i5 = vo9Var.f;
        View view = vo9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i5 != 0) {
            if (i5 == 1) {
                m4c m4cVar = (m4c) view;
                if (i == twoStepVerificationActivity.O) {
                    m4cVar.setText(uo6.M0(2131745104, null));
                    return;
                } else if (i == twoStepVerificationActivity.R) {
                    m4cVar.setText(uo6.M0(2131751065, null));
                    return;
                } else if (i == twoStepVerificationActivity.Y) {
                    int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                    if (max > 86400) {
                        format = uo6.G(max / 86400, "Days", new Object[0]);
                    } else if (max >= 3600) {
                        format = uo6.G(max / 3600, "Hours", new Object[0]);
                    } else {
                        format = String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60));
                    }
                    m4cVar.setText(uo6.a0("RestorePasswordResetIn", null, 2131745630, format));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        u5c u5cVar = (u5c) view;
        if (i != twoStepVerificationActivity.W && i != twoStepVerificationActivity.X) {
            f8c.X(u5cVar.getTextView(), d7c.A6, null);
        } else {
            f8c.X(u5cVar.getTextView(), d7c.k6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            u5cVar.b(uo6.M0(2131752484, null), true);
        } else if (i != twoStepVerificationActivity.N) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                u5cVar.b(uo6.M0(2131743391, null), true);
            } else if (i == twoStepVerificationActivity.Q) {
                u5cVar.b(uo6.M0(2131752474, null), false);
            } else if (i == twoStepVerificationActivity.P) {
                u5cVar.b(uo6.M0(2131745071, null), false);
            } else if (i == twoStepVerificationActivity.W) {
                if (twoStepVerificationActivity.H.pending_reset_date == 0) {
                    i4 = 2131750509;
                } else {
                    i4 = 2131745654;
                }
                u5cVar.b(uo6.M0(i4, null), false);
            } else if (i == twoStepVerificationActivity.X) {
                u5cVar.b(uo6.M0(2131752514, null), false);
            }
        } else {
            u5cVar.b(uo6.M0(2131745105, null), true);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View u5cVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        u5cVar = new m4c(context);
                    } else {
                        u5cVar = new qua(context, (hd9) null);
                    }
                } else {
                    u5cVar = twoStepVerificationActivity.n;
                    cn.F2(u5cVar);
                }
            } else {
                u5cVar = twoStepVerificationActivity.d;
                cn.F2(u5cVar);
            }
        } else {
            u5cVar = new u5c(context);
        }
        vo9 vo9Var = new vo9(u5cVar);
        if (i != 2 && i != 3) {
            return vo9Var;
        }
        vo9Var.q(false);
        return vo9Var;
    }
}
