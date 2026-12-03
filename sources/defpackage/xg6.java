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
public class xg6 extends nh0 {
    public int E;
    public maa F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public u87 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final stb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public pg6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    public xg6(Context context, int i, long j, boolean z, stb stbVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = ygc.t0;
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
        this.T = stbVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 6) {
            if (kh6.f(this.x).h(this.M) == null && this.G == null) {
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
                kh6.d(location, this.e ? 1 : 0, this);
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
                kh6.d(location, 0, this);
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
            kh6.d(location, i, this);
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
        u87 u87Var = this.O;
        if (u87Var != null) {
            if (i == 1) {
                return u87Var;
            }
            if (i > 4 && i < this.Q.size() + 5) {
                return this.Q.get(i - 5);
            }
            return null;
        }
        int i2 = 2;
        if (b == 2) {
            jh6 h = kh6.f(this.x).h(this.M);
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
            m(1, 2);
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
        long e = ygc.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((rg6) this.Q.get(i)).a == e || ((rg6) this.Q.get(i)).b.out) {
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
            bd9 bd9Var = (bd9) frameLayout.getLayoutParams();
            if (bd9Var == null) {
                bd9Var = new bd9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) bd9Var).height = this.E;
            }
            this.d0.setLayoutParams(bd9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(maa maaVar) {
        String M0;
        if (maaVar != null) {
            byte b = this.L;
            if (b == 8) {
                if (!TextUtils.isEmpty(this.I)) {
                    M0 = this.I;
                } else if (!TextUtils.isEmpty(this.J)) {
                    M0 = this.J;
                } else if (this.R) {
                    M0 = qf6.M0(2131748522, null);
                } else {
                    M0 = qf6.M0(2131743516, null);
                }
                maaVar.b(qf6.M0(2131745224, null), M0);
                maaVar.setHasLocation(true);
                return;
            }
            String str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    maaVar.b(qf6.M0(2131745324, null), qf6.a0(null, null, 2131754688, qf6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    maaVar.setHasLocation(true);
                    return;
                }
                String M02 = qf6.M0(2131745324, null);
                if (!this.b0) {
                    str = qf6.M0(2131748522, null);
                }
                maaVar.b(M02, str);
                maaVar.setHasLocation(!this.b0);
                return;
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (!TextUtils.isEmpty(this.J)) {
                str = this.J;
            } else {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = qf6.M0(2131748522, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = qf6.M0(2131748522, null);
                    }
                }
            }
            if (this.X) {
                maaVar.b(qf6.M0(2131753922, null), str);
            } else if (b == 4) {
                maaVar.b(qf6.M0(2131752168, null), str);
            } else {
                maaVar.b(qf6.M0(2131745303, null), str);
            }
            maaVar.setHasLocation(true);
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
                jh6 h = kh6.f(this.x).h(this.M);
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
        jh6 h;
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
                        h = kh6.f(this.x).h(this.M);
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
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        long j;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                int i3 = 2;
                if (i2 != 2) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            if (i2 != 8) {
                                if (i2 == 12) {
                                    ah6 ah6Var = (ah6) view;
                                    if (this.c0) {
                                        if (i != 1 || this.W == null) {
                                            z2 = false;
                                        }
                                        ah6Var.a(null, 2, z2, false);
                                        return;
                                    } else if (i == 1) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = this.V;
                                        if (this.W == null) {
                                            z2 = false;
                                        }
                                        ah6Var.a(tL_messageMediaVenue, 2, z2, this.U);
                                        return;
                                    } else {
                                        ah6Var.a(this.W, 2, false, this.U);
                                        return;
                                    }
                                }
                                return;
                            }
                            qpa qpaVar = (qpa) view;
                            if (this.L == 6) {
                                qpaVar.b(this.O, this.G, this.b0);
                                return;
                            }
                            TLRPC.TL_channelLocation tL_channelLocation = this.P;
                            long j2 = this.M;
                            if (tL_channelLocation != null) {
                                TextView textView = qpaVar.f;
                                Location location = qpaVar.y;
                                bf0 bf0Var = qpaVar.c;
                                qpaVar.F = ygc.t0;
                                String str = tL_channelLocation.address;
                                qpaVar.n = null;
                                boolean D = vh3.D(j2);
                                int i4 = qpaVar.F;
                                String str2 = "";
                                if (D) {
                                    TLRPC.User X1 = ah7.s1(i4).X1(Long.valueOf(j2));
                                    if (X1 != null) {
                                        qpaVar.n = new pc0(0, X1);
                                        str2 = mhc.r(X1);
                                        bf0Var.g(X1, qpaVar.n);
                                    }
                                } else {
                                    TLRPC.Chat M0 = ah7.s1(i4).M0(Long.valueOf(-j2));
                                    if (M0 != null) {
                                        pc0 pc0Var = new pc0(M0);
                                        qpaVar.n = pc0Var;
                                        str2 = M0.title;
                                        bf0Var.g(M0, pc0Var);
                                    }
                                }
                                qpaVar.d.l(str2, false);
                                location.setLatitude(tL_channelLocation.geo_point.lat);
                                location.setLongitude(tL_channelLocation.geo_point._long);
                                qpaVar.h = true;
                                textView.setSingleLine(true);
                                textView.setText(str);
                                return;
                            }
                            u87 u87Var = this.O;
                            if (u87Var != null) {
                                if (i == 1) {
                                    qpaVar.b(u87Var, this.G, this.b0);
                                    return;
                                }
                                i3 = 5;
                            }
                            int i5 = i - i3;
                            jh6 h = kh6.f(this.x).h(j2);
                            if (h != null && h.d != Integer.MAX_VALUE) {
                                i5--;
                            }
                            if (i5 >= 0 && i5 < this.Q.size()) {
                                rg6 rg6Var = (rg6) this.Q.get(i5);
                                Location location2 = this.G;
                                bf0 bf0Var2 = qpaVar.c;
                                ura uraVar = qpaVar.d;
                                Location location3 = qpaVar.y;
                                qpaVar.x = rg6Var;
                                boolean D2 = vh3.D(rg6Var.a);
                                int i6 = qpaVar.F;
                                if (D2) {
                                    TLRPC.User X12 = ah7.s1(i6).X1(Long.valueOf(rg6Var.a));
                                    if (X12 != null) {
                                        qpaVar.n.q(X12);
                                        uraVar.l(jx2.m(0, X12.first_name, X12.last_name), false);
                                        bf0Var2.g(X12, qpaVar.n);
                                    }
                                } else {
                                    TLRPC.Chat M02 = ah7.s1(i6).M0(Long.valueOf(-rg6Var.a));
                                    if (M02 != null) {
                                        qpaVar.n.p(M02);
                                        uraVar.l(M02.title, false);
                                        bf0Var2.g(M02, qpaVar.n);
                                    }
                                }
                                wn5 a = rg6Var.e.a();
                                location3.setLatitude(a.a);
                                location3.setLongitude(a.b);
                                TLRPC.Message message = rg6Var.b;
                                int i7 = message.edit_date;
                                if (i7 != 0) {
                                    j = i7;
                                } else {
                                    j = message.date;
                                }
                                String D3 = qf6.D(j);
                                TextView textView2 = qpaVar.f;
                                if (location2 != null) {
                                    textView2.setText(D3 + " - " + qf6.y(location3.distanceTo(location2), 0, null));
                                    return;
                                }
                                textView2.setText(D3);
                                return;
                            }
                            return;
                        }
                        maa maaVar = (maa) view;
                        if (this.G == null) {
                            z2 = false;
                        }
                        maaVar.setHasLocation(z2);
                        return;
                    }
                    maa maaVar2 = (maa) view;
                    if (this.G != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    maaVar2.setHasLocation(z);
                    int i8 = i + 1;
                    if (i8 >= b() || d(i8) != 7) {
                        z2 = false;
                    }
                    maaVar2.y = z2;
                    maaVar2.invalidate();
                    return;
                }
                ((hj5) view).setText(qf6.M0(2131748580, null));
                return;
            }
            maa maaVar3 = (maa) view;
            maa maaVar4 = this.F;
            if (maaVar4 == null || !maaVar4.isAttachedToWindow()) {
                this.F = maaVar3;
            }
            R(maaVar3);
            return;
        }
        bd9 bd9Var = (bd9) view.getLayoutParams();
        if (bd9Var == null) {
            bd9Var = new bd9(-1, this.E);
        } else {
            ((ViewGroup.MarginLayoutParams) bd9Var).height = this.E;
        }
        view.setLayoutParams(bd9Var);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        lh6 lh6Var;
        Context context = this.y;
        if (i != 0) {
            stb stbVar = this.T;
            if (i != 1) {
                if (i != 2) {
                    long j = this.M;
                    switch (i) {
                        case 6:
                            maa maaVar = new maa(stbVar, context, true, false);
                            maaVar.setDialogId(j);
                            view = maaVar;
                            break;
                        case 7:
                            maa maaVar2 = new maa(stbVar, context, true, true);
                            maaVar2.setDialogId(j);
                            view = maaVar2;
                            break;
                        case 8:
                            byte b = this.L;
                            if (b != 4 && b != 5 && b != 3) {
                                i2 = 54;
                            } else {
                                i2 = 16;
                            }
                            lh6Var = new qpa(i2, stbVar, context, true);
                            view = lh6Var;
                            break;
                        case 9:
                            lh6 lh6Var2 = new lh6(context, stbVar);
                            lh6Var2.setOnButtonClick(new oe5(this, (byte) 20));
                            lh6Var = lh6Var2;
                            view = lh6Var;
                            break;
                        case 10:
                            View fiaVar = new fia(context, (ep9) null);
                            new qo2(new ColorDrawable(wtb.v0(wtb.a7, stbVar)), wtb.W0(context, 2131231236, wtb.b7)).x = true;
                            view = fiaVar;
                            break;
                        case 11:
                            View view2 = new View(context);
                            view2.setTag(-33024);
                            view = view2;
                            break;
                        case 12:
                            ah6 ah6Var = new ah6(context, stbVar);
                            ah6Var.setAllowTextAnimation(true);
                            view = ah6Var;
                            break;
                        case 13:
                            view = this.Z;
                            break;
                        default:
                            view = new View(context);
                            break;
                    }
                } else {
                    view = new hj5(context, stbVar);
                }
            } else {
                view = new maa(stbVar, context, false, false);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new bd9(-1, this.E));
            view = frameLayout;
        }
        return new pd9(view);
    }

    @Override
    public final void y(pd9 pd9Var) {
        if (pd9Var.f == 1) {
            this.F = (maa) pd9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
