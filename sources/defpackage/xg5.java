package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class xg5 extends lc9 {
    public final Context c;
    public final yg5 d;

    public xg5(yg5 yg5Var, Context context) {
        this.d = yg5Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        yg5 yg5Var = this.d;
        if (b != yg5Var.r && b != yg5Var.n && b != yg5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        yg5 yg5Var = this.d;
        if (yg5Var.e) {
            return 0;
        }
        return yg5Var.x;
    }

    @Override
    public final int d(int i) {
        yg5 yg5Var = this.d;
        if (i != yg5Var.n && i != yg5Var.s && i != yg5Var.r) {
            if (i != yg5Var.w && i != yg5Var.h) {
                if (i == 0) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        String str;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        yg5 yg5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    pqb pqbVar = (pqb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = yg5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    pqbVar.a.setText(str);
                    pqbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            grb grbVar = (grb) view;
            if (i == yg5Var.w) {
                grbVar.setText("");
                return;
            } else if (i == yg5Var.h) {
                TLRPC.Chat M0 = yg5Var.getMessagesController().M0(Long.valueOf(yg5Var.d));
                if (oe2.T(M0) && !M0.megagroup) {
                    grbVar.setText(qf6.M0(2131752350, null));
                    return;
                } else {
                    grbVar.setText(qf6.M0(2131748654, null));
                    return;
                }
            } else {
                return;
            }
        }
        osb osbVar = (osb) view;
        if (i == yg5Var.n) {
            osbVar.b(qf6.M0(2131751719, null), true);
        } else if (i == yg5Var.s) {
            osbVar.b(qf6.M0(2131745171, null), false);
        } else if (i == yg5Var.r) {
            osbVar.b(qf6.M0(2131745735, null), true);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                uub.X(textView, wtb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (qf6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (qf6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, sye.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                uub.h(wtb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new grb(context);
            }
        } else {
            FrameLayout osbVar = new osb(context);
            uub.h(wtb.d6, null, osbVar);
            frameLayout = osbVar;
        }
        return new pd9(frameLayout);
    }
}
