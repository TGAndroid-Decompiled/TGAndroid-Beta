package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class yj5 extends ai9 {
    public final Context c;
    public final zj5 d;

    public yj5(zj5 zj5Var, Context context) {
        this.d = zj5Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int b = cj9Var.b();
        zj5 zj5Var = this.d;
        if (b != zj5Var.r && b != zj5Var.n && b != zj5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        zj5 zj5Var = this.d;
        if (zj5Var.e) {
            return 0;
        }
        return zj5Var.x;
    }

    @Override
    public final int d(int i) {
        zj5 zj5Var = this.d;
        if (i != zj5Var.n && i != zj5Var.s && i != zj5Var.r) {
            if (i != zj5Var.w && i != zj5Var.h) {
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
    public final void t(cj9 cj9Var, int i) {
        String str;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        zj5 zj5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    fxb fxbVar = (fxb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = zj5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    fxbVar.a.setText(str);
                    fxbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            wxb wxbVar = (wxb) view;
            if (i == zj5Var.w) {
                wxbVar.setText("");
                return;
            } else if (i == zj5Var.h) {
                TLRPC.Chat M0 = zj5Var.getMessagesController().M0(Long.valueOf(zj5Var.d));
                if (bf2.T(M0) && !M0.megagroup) {
                    wxbVar.setText(wi6.M0(2131752349, null));
                    return;
                } else {
                    wxbVar.setText(wi6.M0(2131748580, null));
                    return;
                }
            } else {
                return;
            }
        }
        fzb fzbVar = (fzb) view;
        if (i == zj5Var.n) {
            fzbVar.b(wi6.M0(2131751718, null), true);
        } else if (i == zj5Var.s) {
            fzbVar.b(wi6.M0(2131745042, null), false);
        } else if (i == zj5Var.r) {
            fzbVar.b(wi6.M0(2131745612, null), true);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                r1c.X(textView, p0c.A6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (wi6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (wi6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, o6f.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                r1c.h(p0c.X5, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new wxb(context);
            }
        } else {
            FrameLayout fzbVar = new fzb(context);
            r1c.h(p0c.X5, null, fzbVar);
            frameLayout = fzbVar;
        }
        return new cj9(frameLayout);
    }
}
