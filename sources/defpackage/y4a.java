package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class y4a extends ka {
    public final kqb d;
    public final Context e;
    public l99 f;
    public ArrayList n;
    public boolean s;
    public m65 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public y4a(kqb kqbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = kqbVar;
        ak9 ak9Var = new ak9(this, (byte) 4);
        rg7 a0 = rg7.a0(pdc.t0);
        a0.a.c(new z20(a0, ak9Var, (byte) 8));
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ce7.s1(pdc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        if (!hashMap.isEmpty() && (num = (Integer) hashMap.get(Long.valueOf(chat.id))) != null) {
            return num.intValue();
        }
        return chat.participants_count;
    }

    public final void G() {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            g(this.n.size() - 1);
        }
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            return ((x4a) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            x4a x4aVar = (x4a) arrayList.get(i);
            int i4 = na9Var.f;
            View view = na9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                p5a p5aVar = (p5a) view;
                x4aVar.getClass();
                TLRPC.User user = x4aVar.c;
                if (user != null) {
                    p5aVar.setUser(user);
                    String str = x4aVar.g;
                    if (str != null) {
                        p5aVar.setSubtitle(str);
                        nrb.W(p5aVar.e, pqb.r5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = x4aVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            p5aVar.setUser(pdc.h(pdc.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            p5aVar.setUser(ce7.s1(pdc.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(inputPeer.chat_id));
                            p5aVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = ce7.s1(pdc.t0).M0(Long.valueOf(inputPeer.channel_id));
                            p5aVar.h(F(M02), M02);
                        }
                    }
                }
                p5aVar.c(x4aVar.j, false);
                p5aVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((x4a) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                p5aVar.setDivider(z);
                if (i6 < this.n.size() && ((x4a) this.n.get(i6)).a == 7) {
                    p5aVar.setDivider(false);
                }
                p5aVar.setOptions(x4aVar.m);
                fec fecVar = x4aVar.n;
                fec fecVar2 = x4aVar.o;
                ImageView imageView = p5aVar.G;
                ImageView imageView2 = p5aVar.E;
                if (fecVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p5aVar.y = z2;
                if (z2 && p5aVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(fecVar);
                if (fecVar2 == null) {
                    z3 = false;
                }
                p5aVar.F = z3;
                if (z3 && p5aVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(fecVar2);
                p5aVar.g(this.E, false);
            } else if (i4 == 6) {
                g5a g5aVar = (g5a) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((x4a) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                g5aVar.w = x4aVar.e;
                g5aVar.f();
                g5aVar.setDivider(z3);
                g5aVar.c(x4aVar.j, false);
            } else if (i4 == -1) {
                int i7 = x4aVar.k;
                if (i7 < 0) {
                    i7 = (int) (gl.q.y * 0.3f);
                }
                view.setLayoutParams(new z99(-1, i7));
            } else if (i4 == 7) {
                ((i5a) view).setLetter(x4aVar.f);
            } else if (i4 == 5) {
                try {
                    ((o5b) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                m65 m65Var = (m65) view;
                if (TextUtils.equals(m65Var.getText(), x4aVar.f)) {
                    String str2 = x4aVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    m65Var.a(str2, x4aVar.l);
                } else {
                    m65Var.setText(yv3.p(x4aVar.f, m65Var.getTextView(), null));
                    if (!TextUtils.isEmpty(x4aVar.g)) {
                        String str3 = x4aVar.g;
                        slb slbVar = x4aVar.l;
                        ri riVar = m65Var.b;
                        riVar.c(str3, false, true);
                        riVar.setOnClickListener(slbVar);
                        riVar.setVisibility(0);
                    }
                }
                this.w = m65Var;
            } else if (i4 == 9) {
                hnb hnbVar = (hnb) view;
                hnbVar.g(pqb.v6, pqb.u6);
                hnbVar.o(x4aVar.i, x4aVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != x4aVar.p) {
                    gl.C2(x4aVar.p);
                    frameLayout.addView(x4aVar.p, que.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View m65Var;
        p5a p5aVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            p5aVar = view;
        } else if (i == 3) {
            p5aVar = new p5a(this.e, this.x, this.y, this.d, this.s);
        } else {
            kqb kqbVar = this.d;
            if (i == 5) {
                o5b o5bVar = new o5b(context, null, 1, kqbVar);
                o5bVar.d.setText(sc6.M0(2131747890, null));
                o5bVar.e.setText(sc6.M0(2131745527, null));
                o5bVar.a.setTranslationY(gl.M(24.0f));
                p5aVar = o5bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    m65Var = new i5a(context, kqbVar);
                    m65Var.setTag(-33024);
                    if (z) {
                        m65Var.setBackground(null);
                    }
                } else if (i == 6) {
                    m65Var = new g5a(context, kqbVar);
                    m65Var.setTag(-33024);
                    if (z) {
                        m65Var.setBackground(null);
                    }
                } else if (i == 8) {
                    m65Var = new m65(context, kqbVar);
                    m65Var.setTag(-33024);
                    if (z) {
                        m65Var.setBackground(null);
                    }
                } else if (i == 9) {
                    hnb hnbVar = new hnb(context, kqbVar);
                    hnbVar.n = (byte) 16;
                    hnbVar.x = 19;
                    p5aVar = hnbVar;
                } else if (i == 10) {
                    p5aVar = new FrameLayout(context);
                } else {
                    p5aVar = new View(context);
                }
                p5aVar = m65Var;
            }
        }
        return new na9(p5aVar);
    }

    @Override
    public final void y(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof p5a) {
            ((p5a) view).g(this.E, false);
        }
    }
}
