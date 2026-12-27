package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class zwa extends no9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final bxa h;

    public zwa(bxa bxaVar, Context context) {
        this.h = bxaVar;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f != 1) {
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
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        long j;
        int M;
        if (pp9Var.f == 0) {
            lxa lxaVar = (lxa) pp9Var.a;
            if (i == 1 && this.d) {
                lxaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                bxa bxaVar = this.h;
                TLRPC.Dialog dialog = bxaVar.w2;
                if (E != null && bxaVar.O1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                cxa cxaVar = lxaVar.b;
                int i2 = lxaVar.f;
                vg0 vg0Var = lxaVar.a;
                TextView textView = lxaVar.c;
                if (dialog != null) {
                    TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (O0 != null) {
                        if (O0.monoforum) {
                            j = 0;
                            textView.setText(kq7.w1(i2).E1(dm3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (yg2.p0(O0)) {
                        vg0Var.setAnimatedEmojiDrawable(null);
                        vg0Var.setImageDrawable(null);
                        long n = dm3.n(E.from_id);
                        if (dm3.D(n)) {
                            TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(n));
                            qsd.X(textView, ord.d5, lxaVar.h);
                            cxaVar.q(b2);
                            if (b2 != null) {
                                textView.setText(b03.m(0, b2.first_name, b2.last_name));
                            } else {
                                textView.setText("");
                            }
                            vg0Var.g(b2, cxaVar);
                            vg0Var.setRoundRadius(an.M(28.0f));
                        } else {
                            TLRPC.Chat O02 = kq7.w1(i2).O0(Long.valueOf(n));
                            if (O02 != null) {
                                textView.setText(O02.title);
                            } else {
                                textView.setText("");
                            }
                            cxaVar.p(O02);
                            vg0Var.g(O0, cxaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        vg0Var.setImageDrawable(null);
                        vg0Var.setAnimatedEmojiDrawable(new pn(13, mfe.w0, E.icon_emoji_id));
                    } else {
                        vg0Var.setAnimatedEmojiDrawable(null);
                        gx4 gx4Var = new gx4(E.icon_color);
                        pf6 pf6Var = new pf6(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        pf6Var.a(str);
                        pf6Var.i = 1.8f;
                        kr2 kr2Var = new kr2(gx4Var, pf6Var, 0, 0);
                        kr2Var.x = true;
                        vg0Var.setImageDrawable(kr2Var);
                    }
                    if (O0 != null && O0.forum && !z) {
                        M = an.M(16.0f);
                    } else {
                        M = an.M(28.0f);
                    }
                    vg0Var.setRoundRadius(M);
                    lxaVar.d = dialog.id;
                    lxaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new bp9(-1, a.getCurrentActionBarHeight()));
        } else {
            lxa lxaVar = new lxa(context, this.h.K0);
            lxaVar.setLayoutParams(new bp9(-1, an.M(100.0f)));
            view = lxaVar;
        }
        return new pp9(view);
    }
}
