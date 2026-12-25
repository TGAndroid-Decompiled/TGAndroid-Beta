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
public final class yja extends oa {
    public final z6c d;
    public final Context e;
    public un9 f;
    public ArrayList n;
    public boolean s;
    public rh5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public yja(z6c z6cVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = z6cVar;
        yw9 yw9Var = new yw9(this, (byte) 5);
        qs7 a0 = qs7.a0(yuc.w0);
        a0.a.b(new a30(a0, yw9Var, (byte) 11));
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = cq7.w1(yuc.w0).P0(chat.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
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
            return ((xja) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            xja xjaVar = (xja) arrayList.get(i);
            int i4 = vo9Var.f;
            View view = vo9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                qka qkaVar = (qka) view;
                xjaVar.getClass();
                TLRPC.User user = xjaVar.c;
                if (user != null) {
                    qkaVar.setUser(user);
                    String str = xjaVar.g;
                    if (str != null) {
                        qkaVar.setSubtitle(str);
                        f8c.W(qkaVar.e, d7c.l5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = xjaVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            qkaVar.setUser(yuc.h(yuc.w0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            qkaVar.setUser(cq7.w1(yuc.w0).b2(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(inputPeer.chat_id));
                            qkaVar.h(F(O0), O0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat O02 = cq7.w1(yuc.w0).O0(Long.valueOf(inputPeer.channel_id));
                            qkaVar.h(F(O02), O02);
                        }
                    }
                }
                qkaVar.c(xjaVar.j, false);
                qkaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((xja) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                qkaVar.setDivider(z);
                if (i6 < this.n.size() && ((xja) this.n.get(i6)).a == 7) {
                    qkaVar.setDivider(false);
                }
                qkaVar.setOptions(xjaVar.m);
                ovc ovcVar = xjaVar.n;
                ovc ovcVar2 = xjaVar.o;
                ImageView imageView = qkaVar.J;
                ImageView imageView2 = qkaVar.H;
                if (ovcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qkaVar.y = z2;
                if (z2 && qkaVar.K) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(ovcVar);
                if (ovcVar2 == null) {
                    z3 = false;
                }
                qkaVar.I = z3;
                if (z3 && qkaVar.K) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(ovcVar2);
                qkaVar.g(this.H, false);
            } else if (i4 == 6) {
                hka hkaVar = (hka) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((xja) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                hkaVar.w = xjaVar.e;
                hkaVar.f();
                hkaVar.setDivider(z3);
                hkaVar.c(xjaVar.j, false);
            } else if (i4 == -1) {
                int i7 = xjaVar.k;
                if (i7 < 0) {
                    i7 = (int) (cn.q.y * 0.3f);
                }
                view.setLayoutParams(new ho9(-1, i7));
            } else if (i4 == 7) {
                ((jka) view).setLetter(xjaVar.f);
            } else if (i4 == 5) {
                try {
                    ((plb) view).b.getImageReceiver().v0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                rh5 rh5Var = (rh5) view;
                if (TextUtils.equals(rh5Var.getText(), xjaVar.f)) {
                    String str2 = xjaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    rh5Var.a(str2, xjaVar.l);
                } else {
                    rh5Var.setText(s24.q(xjaVar.f, rh5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(xjaVar.g)) {
                        String str3 = xjaVar.g;
                        i1c i1cVar = xjaVar.l;
                        nk nkVar = rh5Var.b;
                        nkVar.c(str3, false, true);
                        nkVar.setOnClickListener(i1cVar);
                        nkVar.setVisibility(0);
                    }
                }
                this.w = rh5Var;
            } else if (i4 == 9) {
                w3c w3cVar = (w3c) view;
                w3cVar.g(d7c.p6, d7c.o6);
                w3cVar.o(xjaVar.i, xjaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != xjaVar.p) {
                    cn.F2(xjaVar.p);
                    frameLayout.addView(xjaVar.p, eff.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View rh5Var;
        qka qkaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            qkaVar = view;
        } else if (i == 3) {
            qkaVar = new qka(this.e, this.x, this.y, this.d, this.s);
        } else {
            z6c z6cVar = this.d;
            if (i == 5) {
                plb plbVar = new plb(context, null, 1, z6cVar);
                plbVar.d.setText(uo6.M0(2131747736, null));
                plbVar.e.setText(uo6.M0(2131745369, null));
                plbVar.a.setTranslationY(cn.M(24.0f));
                qkaVar = plbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    rh5Var = new jka(context, z6cVar);
                    rh5Var.setTag(-33024);
                    if (z) {
                        rh5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    rh5Var = new hka(context, z6cVar);
                    rh5Var.setTag(-33024);
                    if (z) {
                        rh5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    rh5Var = new rh5(context, z6cVar);
                    rh5Var.setTag(-33024);
                    if (z) {
                        rh5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    w3c w3cVar = new w3c(context, z6cVar);
                    w3cVar.n = (byte) 16;
                    w3cVar.y = 19;
                    qkaVar = w3cVar;
                } else if (i == 10) {
                    qkaVar = new FrameLayout(context);
                } else {
                    qkaVar = new View(context);
                }
                qkaVar = rh5Var;
            }
        }
        return new vo9(qkaVar);
    }

    @Override
    public final void y(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof qka) {
            ((qka) view).g(this.H, false);
        }
    }
}
