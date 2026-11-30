package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public class zd6 extends og0 {
    public int E;
    public m7a F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public y57 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final kqb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public rd6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    public zd6(Context context, int i, long j, boolean z, kqb kqbVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = pdc.t0;
        this.N = -1;
        this.Q = new ArrayList();
        this.U = true;
        this.b0 = false;
        this.c0 = false;
        this.Y = z3;
        this.y = context;
        this.L = i;
        this.M = j;
        this.S = z;
        this.T = kqbVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i == 6) {
            if (me6.f(this.x).h(this.M) == null && this.G == null) {
                return false;
            }
        } else if (i != 1 && i != 8 && i != 12 && i != 7) {
            return false;
        }
        return true;
    }

    public final void H() {
        Location location = this.H;
        byte b = this.L;
        if (b == 8) {
            if (location != null || (location = this.G) != null) {
                this.R = true;
                Q();
                me6.d(location, this.e ? 1 : 0, this);
                return;
            }
            return;
        }
        int i = 0;
        if (b == 4) {
            if (location != null || (location = this.G) != null) {
                Location location2 = this.K;
                if (location2 == null || location2.distanceTo(location) > 100.0f) {
                    this.J = null;
                }
                this.R = true;
                Q();
                me6.d(location, 0, this);
            }
        } else if (location != null) {
            Location location3 = this.K;
            if (location3 == null || location3.distanceTo(location) > 20.0f) {
                this.J = null;
            }
            this.R = true;
            Q();
            if (this.d) {
                i = 2;
            }
            me6.d(location, i, this);
        }
    }

    public final Object I(int i) {
        byte b = this.L;
        if (b == 4) {
            if (this.J != null) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                tL_messageMediaVenue.address = this.J;
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaVenue.geo = tL_geoPoint;
                Location location = this.H;
                if (location != null) {
                    tL_geoPoint.lat = location.getLatitude();
                    tL_messageMediaVenue.geo._long = this.H.getLongitude();
                    return tL_messageMediaVenue;
                }
                Location location2 = this.G;
                if (location2 != null) {
                    tL_geoPoint.lat = location2.getLatitude();
                    tL_messageMediaVenue.geo._long = this.G.getLongitude();
                }
                return tL_messageMediaVenue;
            }
            return null;
        }
        y57 y57Var = this.O;
        if (y57Var != null) {
            if (i == 1) {
                return y57Var;
            }
            if (i > 4 && i < this.Q.size() + 5) {
                return this.Q.get(i - 5);
            }
            return null;
        }
        int i2 = 2;
        if (b == 2) {
            le6 h = me6.f(this.x).h(this.M);
            if (h != null && h.d != Integer.MAX_VALUE) {
                i2 = 3;
            }
            if (i >= i2) {
                return this.Q.get(i - i2);
            }
            return null;
        }
        return null;
    }

    public final void K(String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location) {
        boolean z;
        boolean z2 = false;
        this.R = false;
        this.K = location;
        byte b = this.L;
        if (b == 8) {
            this.J = str2;
        } else {
            this.J = str;
        }
        if (b == 7 && this.c0) {
            this.V = null;
            this.W = null;
        }
        if (this.W != null) {
            z = true;
        } else {
            z = false;
        }
        if (b == 7) {
            this.V = tL_messageMediaVenue;
            this.W = tL_messageMediaVenue2;
            if (tL_messageMediaVenue2 == null) {
                z2 = true;
            }
            if (z == z2) {
                g(1);
                if (this.W == null) {
                    s(2);
                    return;
                } else {
                    i(2);
                    return;
                }
            }
            l(1, 2);
            return;
        }
        Q();
    }

    public final void L(Location location) {
        this.H = location;
        H();
        Q();
    }

    public final void M(Location location) {
        boolean z;
        int i;
        if (this.G == null) {
            z = true;
        } else {
            z = false;
        }
        this.G = location;
        if (this.H == null) {
            H();
        }
        if (z && (i = this.N) > 0) {
            g(i);
        }
        if (this.O != null) {
            h(1, new Object());
            if (!this.Q.isEmpty()) {
                n(2, this.Q.size(), new Object());
            }
        } else if (this.L != 2) {
            Q();
        } else if (!this.Q.isEmpty()) {
            n(2, this.Q.size(), new Object());
        }
    }

    public void N(ArrayList arrayList) {
        this.Q = new ArrayList(arrayList);
        long e = pdc.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((td6) this.Q.get(i)).a == e || ((td6) this.Q.get(i)).b.out) {
                this.Q.remove(i);
                break;
            }
        }
        f();
    }

    public final void O(boolean z, boolean z2) {
        if (this.b0 == z && this.c0 == z2) {
            return;
        }
        this.b0 = z;
        this.c0 = z2;
        if (z2) {
            this.V = null;
            this.W = null;
        }
        f();
    }

    public final void P(int i) {
        this.E = i;
        FrameLayout frameLayout = this.d0;
        if (frameLayout != null) {
            z99 z99Var = (z99) frameLayout.getLayoutParams();
            if (z99Var == null) {
                z99Var = new z99(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) z99Var).height = this.E;
            }
            this.d0.setLayoutParams(z99Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(m7a m7aVar) {
        String M0;
        if (m7aVar != null) {
            byte b = this.L;
            if (b == 8) {
                if (!TextUtils.isEmpty(this.I)) {
                    M0 = this.I;
                } else if (!TextUtils.isEmpty(this.J)) {
                    M0 = this.J;
                } else if (this.R) {
                    M0 = sc6.M0(2131748525, null);
                } else {
                    M0 = sc6.M0(2131743524, null);
                }
                m7aVar.b(sc6.M0(2131745231, null), M0);
                m7aVar.setHasLocation(true);
                return;
            }
            String str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    m7aVar.b(sc6.M0(2131745331, null), sc6.a0(null, null, 2131754688, sc6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    m7aVar.setHasLocation(true);
                    return;
                }
                String M02 = sc6.M0(2131745331, null);
                if (!this.b0) {
                    str = sc6.M0(2131748525, null);
                }
                m7aVar.b(M02, str);
                m7aVar.setHasLocation(!this.b0);
                return;
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (!TextUtils.isEmpty(this.J)) {
                str = this.J;
            } else {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = sc6.M0(2131748525, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = sc6.M0(2131748525, null);
                    }
                }
            }
            if (this.X) {
                m7aVar.b(sc6.M0(2131753922, null), str);
            } else if (b == 4) {
                m7aVar.b(sc6.M0(2131752168, null), str);
            } else {
                m7aVar.b(sc6.M0(2131745310, null), str);
            }
            m7aVar.setHasLocation(true);
        }
    }

    @Override
    public final int b() {
        int i = 2;
        byte b = this.L;
        if (b != 6 && b != 5 && b != 4 && !this.e) {
            boolean z = this.S;
            int i2 = 0;
            if (b == 7) {
                if (this.W != null) {
                    i2 = 1;
                }
                i = i2 + 2 + (z ? 1 : 0);
            } else if (this.O != null) {
                if (this.Q.isEmpty()) {
                    if (!this.Y) {
                        i2 = 1;
                    }
                } else {
                    i2 = this.Q.size() + 3;
                }
                i = 2 + i2;
            } else if (b == 2) {
                le6 h = me6.f(this.x).h(this.M);
                int size = this.Q.size() + 2;
                if (h != null && h.d != Integer.MAX_VALUE) {
                    i2 = 1;
                }
                i = size + i2;
            } else {
                if (b == 1) {
                    i = 3;
                }
                i += z ? 1 : 0;
            }
        }
        if (this.Z != null && this.a0) {
            return i + 1;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        le6 h;
        if (i == b() - 1 && this.Z != null && this.a0) {
            return 13;
        }
        if (i == 0) {
            return 0;
        }
        byte b = this.L;
        if (b != 6) {
            if (this.S && i == b() - 1) {
                return 11;
            }
            if (b != 5) {
                if (b != 4) {
                    if (b != 2 && b != 1) {
                        h = null;
                    } else {
                        h = me6.f(this.x).h(this.M);
                    }
                    if (this.O != null) {
                        if (this.Q.isEmpty()) {
                            if (i == 2) {
                                return 9;
                            }
                            return 8;
                        } else if (i == 2) {
                            return 10;
                        } else {
                            if (i == 3) {
                                return 2;
                            }
                            if (i == 4) {
                                this.N = i;
                                return 6;
                            }
                            return 8;
                        }
                    } else if (b == 2) {
                        if (i != 2 || h == null || h.d == Integer.MAX_VALUE) {
                            if (i == 1) {
                                if (h == null || h.d != Integer.MAX_VALUE) {
                                    this.N = i;
                                    return 6;
                                }
                            } else {
                                return 8;
                            }
                        }
                        return 7;
                    } else if (b == 1 && i == 2) {
                        if (h != null) {
                            this.N = -1;
                            return 7;
                        }
                        this.N = i;
                        return 6;
                    } else if (b == 7) {
                        return 12;
                    }
                }
                return 1;
            }
            return 8;
        }
        return 8;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        long j;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                int i3 = 2;
                if (i2 != 2) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            if (i2 != 8) {
                                if (i2 == 12) {
                                    ce6 ce6Var = (ce6) view;
                                    if (this.c0) {
                                        if (i != 1 || this.W == null) {
                                            z2 = false;
                                        }
                                        ce6Var.a(null, 2, z2, false);
                                        return;
                                    } else if (i == 1) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = this.V;
                                        if (this.W == null) {
                                            z2 = false;
                                        }
                                        ce6Var.a(tL_messageMediaVenue, 2, z2, this.U);
                                        return;
                                    } else {
                                        ce6Var.a(this.W, 2, false, this.U);
                                        return;
                                    }
                                }
                                return;
                            }
                            mma mmaVar = (mma) view;
                            if (this.L == 6) {
                                mmaVar.b(this.O, this.G, this.b0);
                                return;
                            }
                            TLRPC.TL_channelLocation tL_channelLocation = this.P;
                            long j2 = this.M;
                            if (tL_channelLocation != null) {
                                TextView textView = mmaVar.f;
                                Location location = mmaVar.y;
                                de0 de0Var = mmaVar.c;
                                mmaVar.F = pdc.t0;
                                String str = tL_channelLocation.address;
                                mmaVar.n = null;
                                boolean D = fg3.D(j2);
                                int i4 = mmaVar.F;
                                String str2 = "";
                                if (D) {
                                    TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(j2));
                                    if (X1 != null) {
                                        mmaVar.n = new rb0(0, X1);
                                        str2 = cec.r(X1);
                                        de0Var.g(X1, mmaVar.n);
                                    }
                                } else {
                                    TLRPC.Chat M0 = ce7.s1(i4).M0(Long.valueOf(-j2));
                                    if (M0 != null) {
                                        rb0 rb0Var = new rb0(M0);
                                        mmaVar.n = rb0Var;
                                        str2 = M0.title;
                                        de0Var.g(M0, rb0Var);
                                    }
                                }
                                mmaVar.d.l(str2, false);
                                location.setLatitude(tL_channelLocation.geo_point.lat);
                                location.setLongitude(tL_channelLocation.geo_point._long);
                                mmaVar.h = true;
                                textView.setSingleLine(true);
                                textView.setText(str);
                                return;
                            }
                            y57 y57Var = this.O;
                            if (y57Var != null) {
                                if (i == 1) {
                                    mmaVar.b(y57Var, this.G, this.b0);
                                    return;
                                }
                                i3 = 5;
                            }
                            int i5 = i - i3;
                            le6 h = me6.f(this.x).h(j2);
                            if (h != null && h.d != Integer.MAX_VALUE) {
                                i5--;
                            }
                            if (i5 >= 0 && i5 < this.Q.size()) {
                                td6 td6Var = (td6) this.Q.get(i5);
                                Location location2 = this.G;
                                de0 de0Var2 = mmaVar.c;
                                qoa qoaVar = mmaVar.d;
                                Location location3 = mmaVar.y;
                                mmaVar.x = td6Var;
                                boolean D2 = fg3.D(td6Var.a);
                                int i6 = mmaVar.F;
                                if (D2) {
                                    TLRPC.User X12 = ce7.s1(i6).X1(Long.valueOf(td6Var.a));
                                    if (X12 != null) {
                                        mmaVar.n.q(X12);
                                        qoaVar.l(uv2.m(0, X12.first_name, X12.last_name), false);
                                        de0Var2.g(X12, mmaVar.n);
                                    }
                                } else {
                                    TLRPC.Chat M02 = ce7.s1(i6).M0(Long.valueOf(-td6Var.a));
                                    if (M02 != null) {
                                        mmaVar.n.p(M02);
                                        qoaVar.l(M02.title, false);
                                        de0Var2.g(M02, mmaVar.n);
                                    }
                                }
                                zk5 a = td6Var.e.a();
                                location3.setLatitude(a.a);
                                location3.setLongitude(a.b);
                                TLRPC.Message message = td6Var.b;
                                int i7 = message.edit_date;
                                if (i7 != 0) {
                                    j = i7;
                                } else {
                                    j = message.date;
                                }
                                String D3 = sc6.D(j);
                                TextView textView2 = mmaVar.f;
                                if (location2 != null) {
                                    textView2.setText(D3 + " - " + sc6.y(location3.distanceTo(location2), 0, null));
                                    return;
                                }
                                textView2.setText(D3);
                                return;
                            }
                            return;
                        }
                        m7a m7aVar = (m7a) view;
                        if (this.G == null) {
                            z2 = false;
                        }
                        m7aVar.setHasLocation(z2);
                        return;
                    }
                    m7a m7aVar2 = (m7a) view;
                    if (this.G != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m7aVar2.setHasLocation(z);
                    int i8 = i + 1;
                    if (i8 >= b() || d(i8) != 7) {
                        z2 = false;
                    }
                    m7aVar2.y = z2;
                    m7aVar2.invalidate();
                    return;
                }
                ((kg5) view).setText(sc6.M0(2131748583, null));
                return;
            }
            m7a m7aVar3 = (m7a) view;
            m7a m7aVar4 = this.F;
            if (m7aVar4 == null || !m7aVar4.isAttachedToWindow()) {
                this.F = m7aVar3;
            }
            R(m7aVar3);
            return;
        }
        z99 z99Var = (z99) view.getLayoutParams();
        if (z99Var == null) {
            z99Var = new z99(-1, this.E);
        } else {
            ((ViewGroup.MarginLayoutParams) z99Var).height = this.E;
        }
        view.setLayoutParams(z99Var);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        ne6 ne6Var;
        Context context = this.y;
        if (i != 0) {
            kqb kqbVar = this.T;
            if (i != 1) {
                if (i != 2) {
                    long j = this.M;
                    switch (i) {
                        case 6:
                            m7a m7aVar = new m7a(kqbVar, context, true, false);
                            m7aVar.setDialogId(j);
                            view = m7aVar;
                            break;
                        case 7:
                            m7a m7aVar2 = new m7a(kqbVar, context, true, true);
                            m7aVar2.setDialogId(j);
                            view = m7aVar2;
                            break;
                        case 8:
                            byte b = this.L;
                            if (b != 4 && b != 5 && b != 3) {
                                i2 = 54;
                            } else {
                                i2 = 16;
                            }
                            ne6Var = new mma(i2, kqbVar, context, true);
                            view = ne6Var;
                            break;
                        case 9:
                            ne6 ne6Var2 = new ne6(context, kqbVar);
                            ne6Var2.setOnButtonClick(new qb5(this, (byte) 20));
                            ne6Var = ne6Var2;
                            view = ne6Var;
                            break;
                        case 10:
                            View efaVar = new efa(context, (ck9) null);
                            new in2(new ColorDrawable(pqb.v0(pqb.a7, kqbVar)), pqb.W0(context, 2131231236, pqb.b7)).x = true;
                            view = efaVar;
                            break;
                        case 11:
                            View view2 = new View(context);
                            view2.setTag(-33024);
                            view = view2;
                            break;
                        case 12:
                            ce6 ce6Var = new ce6(context, kqbVar);
                            ce6Var.setAllowTextAnimation(true);
                            view = ce6Var;
                            break;
                        case 13:
                            view = this.Z;
                            break;
                        default:
                            view = new View(context);
                            break;
                    }
                } else {
                    view = new kg5(context, kqbVar);
                }
            } else {
                view = new m7a(kqbVar, context, false, false);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new z99(-1, this.E));
            view = frameLayout;
        }
        return new na9(view);
    }

    @Override
    public final void y(na9 na9Var) {
        if (na9Var.f == 1) {
            this.F = (m7a) na9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
