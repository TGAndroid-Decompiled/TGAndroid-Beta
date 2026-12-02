package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class xja extends lc9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final zja h;

    public xja(zja zjaVar, Context context) {
        this.h = zjaVar;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLRPC.TL_forumTopic E(int i) {
        int i2 = i - 1;
        if (this.d) {
            i2 = i - 2;
        }
        ArrayList arrayList = this.f;
        if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
            return (TLRPC.TL_forumTopic) this.f.get(i2);
        }
        return null;
    }

    @Override
    public final int b() {
        int i;
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            i = arrayList.size() + 1;
        } else {
            i = 0;
        }
        return i + (this.d ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        long j;
        int M;
        if (pd9Var.f == 0) {
            ika ikaVar = (ika) pd9Var.a;
            if (i == 1 && this.d) {
                ikaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                zja zjaVar = this.h;
                TLRPC.Dialog dialog = zjaVar.t2;
                if (E != null && zjaVar.L1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                aka akaVar = ikaVar.b;
                int i2 = ikaVar.f;
                af0 af0Var = ikaVar.a;
                TextView textView = ikaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(zg7.s1(i2).A1(uh3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (ne2.p0(M0)) {
                        af0Var.setAnimatedEmojiDrawable(null);
                        af0Var.setImageDrawable(null);
                        long n = uh3.n(E.from_id);
                        if (uh3.D(n)) {
                            TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(n));
                            vub.X(textView, xtb.j5, ikaVar.h);
                            akaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(ix2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            af0Var.g(X1, akaVar);
                            af0Var.setRoundRadius(ol.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = zg7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            akaVar.p(M02);
                            af0Var.g(M0, akaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        af0Var.setImageDrawable(null);
                        af0Var.setAnimatedEmojiDrawable(new dm(13, ygc.t0, E.icon_emoji_id));
                    } else {
                        af0Var.setAnimatedEmojiDrawable(null);
                        hr4 hr4Var = new hr4(E.icon_color);
                        p66 p66Var = new p66(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        p66Var.a(str);
                        p66Var.i = 1.8f;
                        po2 po2Var = new po2(hr4Var, p66Var, 0, 0);
                        po2Var.x = true;
                        af0Var.setImageDrawable(po2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = ol.M(16.0f);
                    } else {
                        M = ol.M(28.0f);
                    }
                    af0Var.setRoundRadius(M);
                    ikaVar.d = dialog.id;
                    ikaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new bd9(-1, a.getCurrentActionBarHeight()));
        } else {
            ika ikaVar = new ika(context, this.h.H0);
            ikaVar.setLayoutParams(new bd9(-1, ol.M(100.0f)));
            view = ikaVar;
        }
        return new pd9(view);
    }
}
