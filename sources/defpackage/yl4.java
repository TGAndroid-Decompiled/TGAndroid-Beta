package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
public final class yl4 extends an9 {
    public final zl4 c;

    public yl4(zl4 zl4Var) {
        this.c = zl4Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.K;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            zl4 zl4Var = this.c;
            if (i != zl4Var.R && i != zl4Var.N) {
                if (i == zl4Var.L) {
                    return 3;
                }
                if (i >= zl4Var.P && i < zl4Var.Q) {
                    return 4;
                }
                if (i != zl4Var.O && i != zl4Var.M) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        zl4 zl4Var = this.c;
        ArrayList arrayList = zl4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = zl4Var.d;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            zl4Var.T = (nl4) view;
            zl4Var.s0();
        } else if (i2 == 2) {
            r3c r3cVar = (r3c) view;
            if (i == zl4Var.R) {
                r3cVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    r3cVar.setText(on6.M0(2131750706, null));
                    return;
                } else {
                    r3cVar.setText(on6.M0(2131750705, null));
                    return;
                }
            }
            r3cVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                rl4 rl4Var = (rl4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = rl4Var.n;
                t3b t3bVar = rl4Var.c;
                ImageView imageView = rl4Var.d;
                ac acVar = rl4Var.f;
                ac acVar2 = rl4Var.h;
                rl4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                t3bVar.l(str3, false);
                float f2 = rl4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = rl4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        rl4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    rl4Var.w = f;
                    ql4 ql4Var = rl4Var.e;
                    ql4Var.d = f;
                    ql4Var.invalidate();
                    acVar.setAlpha(rl4Var.w);
                    acVar2.setAlpha(rl4Var.w);
                    imageView.setAlpha(rl4Var.w);
                    rl4Var.n.setAlpha(1.0f - rl4Var.w);
                    t3bVar.setAlpha(rl4Var.w);
                    rl4Var.b.setAlpha(1.0f - rl4Var.w);
                    if (str3 == null) {
                        textView.setVisibility(0);
                        imageView.setVisibility(8);
                        acVar.setVisibility(8);
                        acVar2.setVisibility(8);
                        return;
                    }
                    textView.setVisibility(8);
                    imageView.setVisibility(0);
                    acVar.setVisibility(0);
                    acVar2.setVisibility(0);
                }
            } else if (i2 == 4) {
                fo5 fo5Var = (fo5) view;
                Long l = (Long) zl4Var.h.get(i - zl4Var.P);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User X1 = zl4Var.getMessagesController().X1(l);
                    if (X1 != null) {
                        str = muc.r(X1);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = zl4Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        str = M0.title;
                        if (M0.participants_count != 0) {
                            boolean V = dg2.V(M0);
                            int i4 = M0.participants_count;
                            if (V) {
                                str2 = on6.H(',', "Subscribers", i4);
                                chat = M0;
                            } else {
                                str2 = on6.H(',', "Members", i4);
                                chat = M0;
                            }
                        } else if (dg2.V(M0)) {
                            str2 = on6.N0("ChannelPublic");
                            chat = M0;
                        } else {
                            str2 = on6.N0("MegaPublic");
                            chat = M0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = M0;
                    }
                }
                if (arrayList.contains(l)) {
                    fo5Var.setForbiddenCheck(false);
                    fo5Var.c(zl4Var.e.contains(l), false);
                } else {
                    fo5Var.setForbiddenCheck(true);
                    fo5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = on6.M0(2131750730, null);
                        } else {
                            str2 = on6.M0(2131750698, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (dg2.V(chat)) {
                            str2 = on6.M0(2131750728, null);
                        } else {
                            str2 = on6.M0(2131750717, null);
                        }
                    }
                }
                fo5Var.setTag(l);
                fo5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                gv4 gv4Var = (gv4) view;
                if (gv4Var == zl4Var.S) {
                    zl4Var.S = null;
                }
                if (i == zl4Var.M) {
                    gv4Var.b(on6.M0(2131748834, null), false);
                    gv4Var.a("", null);
                    return;
                }
                zl4Var.S = gv4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    zl4Var.r0(false);
                    return;
                }
                gv4Var.b(on6.M0(2131750712, null), false);
                gv4Var.a("", null);
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        zl4 zl4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = zl4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, zdf.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            h7b h7bVar = new h7b(parentActivity);
            frameLayout.a = h7bVar;
            m7c.X(h7bVar, j6c.v6, null);
            h7bVar.setTextSize(1, 14.0f);
            h7bVar.setGravity(17);
            h7bVar.setLines(2);
            frameLayout.addView(h7bVar, zdf.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new r3c(zl4Var.getParentActivity());
            } else if (i == 3) {
                View xl4Var = new xl4(this, zl4Var.getParentActivity(), zl4Var);
                xl4Var.setLayoutParams(new on9(-1, -2));
                m7c.h(j6c.X5, null, xl4Var);
                view2 = xl4Var;
            } else if (i == 4) {
                View fo5Var = new fo5(zl4Var.getParentActivity(), 1, 0, false);
                m7c.h(j6c.X5, null, fo5Var);
                view = fo5Var;
            } else if (i == 5) {
                View gv4Var = new gv4(zl4Var.getParentActivity());
                m7c.h(j6c.X5, null, gv4Var);
                view = gv4Var;
            }
            return new co9(view2);
        }
        view2 = view;
        return new co9(view2);
    }
}
