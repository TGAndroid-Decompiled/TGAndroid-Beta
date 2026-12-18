package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class xn5 extends e implements r18, df4, View.OnClickListener, zmd {
    public sx4 H;
    public boolean I;
    public ga1 J;
    public final long K;
    public final long L;
    public TLRPC.ChatFull M;
    public cu6 N;
    public final int O;
    public String P;
    public final int Q;
    public final boolean R;
    public final boolean S;
    public final boolean T;
    public final boolean U;
    public final boolean V;
    public boolean W;
    public boolean X;
    public final int Y;
    public final boolean Z;
    public final byte a;
    public final boolean a0;
    public final ef4 b;
    public eo5 b0;
    public final fo0 c;
    public eo5 c0;
    public dt1 d;
    public cu6 d0;
    public ea1 e;
    public ArrayList e0;
    public ky4 f;
    public eo5 f0;
    public int g0;
    public on5 h;
    public fm8 h0;
    public boolean i0;
    public final HashSet j0;
    public boolean k0;
    public boolean l0;
    public ArrayList m0;
    public bn9 n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public ug6 r;
    public int r0;
    public rkb s;
    public final Rect s0;
    public final jw3 t0;
    public final ca5 u0;
    public f2d v0;
    public vn5 w;
    public final ArrayList w0;
    public sn5 x;
    public final RectF x0;
    public rn5 y;
    public final RectF y0;

    public xn5(Bundle bundle) {
        super(bundle);
        byte b;
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        i83 i83Var = i83.h;
        this.b = new ef4(3, this, i83Var, 350L);
        this.c = new fo0(4, this, i83Var, 350L, false);
        this.d0 = new cu6();
        this.e0 = new ArrayList();
        this.j0 = new HashSet();
        this.p0 = -4;
        this.s0 = new Rect();
        ArrayList arrayList = new ArrayList(2);
        this.w0 = arrayList;
        RectF rectF = new RectF();
        this.x0 = rectF;
        RectF rectF2 = new RectF();
        this.y0 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        int i3 = bundle.getInt("chatType", 0);
        this.Q = i3;
        this.R = bundle.getBoolean("forImport", false);
        boolean z = bundle.getBoolean("isAlwaysShare", false);
        this.S = z;
        boolean z2 = bundle.getBoolean("isNeverShare", false);
        this.T = z2;
        boolean z3 = bundle.getBoolean("isCall", false);
        this.U = z3;
        boolean z4 = bundle.getBoolean("addToGroup", false);
        this.V = z4;
        this.Y = bundle.getInt("chatAddType", 0);
        this.Z = bundle.getBoolean("allowPremium", false);
        this.a0 = bundle.getBoolean("allowMiniapps", false);
        this.K = bundle.getLong("chatId");
        this.L = bundle.getLong("channelId");
        if (!z && !z2 && !z4) {
            if (z3) {
                this.O = getMessagesController().q4.G3.f() - 1;
            } else {
                if (i3 == 0) {
                    i = getMessagesController().V2;
                } else {
                    i = getMessagesController().U2;
                }
                this.O = i;
            }
        } else {
            this.O = 0;
        }
        if (i2 >= 31) {
            this.t0 = new jw3(false);
            this.u0 = new ca5(null);
            return;
        }
        this.t0 = null;
        this.u0 = null;
    }

    public final boolean A0() {
        boolean z;
        int M;
        int M2;
        boolean i = this.d0.i();
        boolean z2 = this.V;
        int i2 = this.Q;
        boolean z3 = false;
        if (!i || i2 == 2 || !z2) {
            long j = this.K;
            if (z2) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String G = on6.G(this.d0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.d0.m(); i3++) {
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.d0.j(i3)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(gz2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    ep7 messagesController = getMessagesController();
                    if (j == 0) {
                        j = this.L;
                    }
                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
                    String str = "";
                    if (this.d0.m() > 5) {
                        int m = this.d0.m();
                        if (M0 != null) {
                            str = M0.title;
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm.V2(on6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.d0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new wqc(cm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        eeVar.X = spannableStringBuilder;
                    } else {
                        if (M0 != null) {
                            str = M0.title;
                        }
                        eeVar.X = cm.V2(on6.a0(null, null, 2131754392, sb, str));
                    }
                    gk2[] gk2VarArr = new gk2[1];
                    if (!dg2.T(M0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        gk2 gk2Var = new gk2(1, this.resourceProvider, getParentActivity());
                        gk2VarArr[0] = gk2Var;
                        gk2Var.setBackground(j6c.K0(false));
                        gk2VarArr[0].setMultiline(true);
                        if (this.d0.m() == 1) {
                            gk2VarArr[0].e(cm.V2(on6.a0(null, null, 2131754386, muc.k(getMessagesController().X1(Long.valueOf(this.d0.j(0))), true))), "", true, false, false);
                        } else {
                            gk2VarArr[0].e(on6.M0(2131754391, null), "", true, false, false);
                        }
                        gk2 gk2Var2 = gk2VarArr[0];
                        if (on6.a0) {
                            M = cm.M(16.0f);
                        } else {
                            M = cm.M(8.0f);
                        }
                        if (on6.a0) {
                            M2 = cm.M(8.0f);
                        } else {
                            M2 = cm.M(16.0f);
                        }
                        gk2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(gk2VarArr[0], zdf.o(-1, -2));
                        gk2VarArr[0].setOnClickListener(new ef(gk2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(on6.M0(2131754479, null), new p34(this, gk2VarArr, (byte) 9));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    showDialog(eeVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.d0.m(); i4++) {
                    arrayList.add(getMessagesController().q1(getMessagesController().X1(Long.valueOf(this.d0.j(i4)))));
                }
                ep7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                    tL_channels_inviteToChannel.channel = messagesController2.h1(j);
                    tL_channels_inviteToChannel.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new vk7(messagesController2, tL_channels_inviteToChannel, j, (byte) 7));
                }
                getNotificationCenter().k(v18.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new zw1(bundle), true);
                return true;
            } else if (this.I) {
                if (z2) {
                    x0(0);
                    return true;
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < this.d0.m(); i5++) {
                    arrayList2.add(Long.valueOf(this.d0.j(i5)));
                }
                if (!this.S && !this.T) {
                    Bundle bundle2 = new Bundle();
                    int size = arrayList2.size();
                    long[] jArr = new long[size];
                    for (int i6 = 0; i6 < size; i6++) {
                        jArr[i6] = ((Long) arrayList2.get(i6)).longValue();
                    }
                    bundle2.putLongArray("result", jArr);
                    bundle2.putInt("chatType", i2);
                    bundle2.putBoolean("forImport", this.R);
                    presentFragment(new co5(bundle2));
                    return true;
                }
                sn5 sn5Var = this.x;
                if (sn5Var != null) {
                    if (this.b0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.c0 != null) {
                        z3 = true;
                    }
                    sn5Var.a(arrayList2, z, z3);
                }
                finishFragment();
                return true;
            }
        }
        return false;
    }

    public final void B0(ArrayList arrayList, boolean z, boolean z2) {
        Object X1;
        HashSet hashSet = this.j0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.k0 = z;
        this.l0 = z2;
        on5 on5Var = this.h;
        if (on5Var == null) {
            this.m0 = arrayList;
            this.n0 = z;
            this.o0 = z2;
            return;
        }
        eo5 eo5Var = this.b0;
        if (z) {
            if (eo5Var == null) {
                eo5 eo5Var2 = new eo5(getParentActivity(), "premium");
                this.b0 = eo5Var2;
                this.h.a(eo5Var2);
                this.b0.setOnClickListener(this);
            }
        } else if (eo5Var != null) {
            on5Var.c(eo5Var);
            this.b0 = null;
        }
        eo5 eo5Var3 = this.c0;
        if (z2) {
            if (eo5Var3 == null) {
                eo5 eo5Var4 = new eo5(getParentActivity(), "miniApps");
                this.c0 = eo5Var4;
                this.h.a(eo5Var4);
                this.c0.setOnClickListener(this);
            }
        } else if (eo5Var3 != null) {
            this.h.c(eo5Var3);
            this.c0 = null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Long l = (Long) obj;
            long longValue = l.longValue();
            if (longValue < 0) {
                X1 = getMessagesController().M0(Long.valueOf(-longValue));
            } else {
                X1 = getMessagesController().X1(l);
            }
            if (X1 != null) {
                eo5 eo5Var5 = new eo5(getParentActivity(), X1);
                this.h.a(eo5Var5);
                eo5Var5.setOnClickListener(this);
            }
        }
        ny4 ny4Var = this.h.d;
        AnimatorSet animatorSet = ny4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ny4Var.a.setupEndValues();
            ny4Var.a.cancel();
        }
        cm.Y3(this.n);
    }

    public final void C0(int i) {
        if (this.isPaused) {
            return;
        }
        cm.L(this.n, new k43(this, i, (byte) 17));
    }

    public final void D0() {
        if (this.J == null) {
            return;
        }
        this.c.a(!this.d0.i(), true);
    }

    public final void E0() {
        vn5 vn5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.Q == 2) {
            n7Var.setHint(on6.M0(2131754389, null));
        } else if (!this.V && ((vn5Var = this.w) == null || vn5Var.K != 0)) {
            if (!this.S && !this.T) {
                if (this.U) {
                    n7Var.setHint(on6.M0(2131747962, null));
                    return;
                } else {
                    n7Var.setHint(on6.M0(2131745193, null));
                    return;
                }
            }
            n7Var.setHint(on6.M0(2131745372, null));
        } else {
            n7Var.setHint(on6.M0(2131745373, null));
        }
    }

    public final void F0() {
        boolean z = this.S;
        int i = this.Q;
        boolean z2 = this.V;
        if (!z && !this.T && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(on6.G(this.d0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.d0.i();
                int i3 = this.O;
                if (i2) {
                    this.actionBar.setSubtitle(on6.a0(null, null, 2131748301, on6.G(i3 + (this.U ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(on6.J0(this.d0.m(), "MembersCountSelected"), Integer.valueOf(this.d0.m()), Integer.valueOf(i3)));
                }
            }
        }
        if (i != 2 && z2) {
            if (this.I && this.e0.isEmpty()) {
                this.H.e(false, true);
                this.I = false;
            } else if (!this.I && !this.e0.isEmpty()) {
                this.H.e(true, true);
                this.I = true;
            }
        }
    }

    public final void G0() {
        try {
            bn9 bn9Var = this.n;
            if (bn9Var != null) {
                bn9Var.E1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            on5 on5Var = this.h;
            if (on5Var != null && on5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof eo5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            s0();
            ky4 ky4Var = this.f;
            ef4 ef4Var2 = this.b;
            ky4Var.setTranslationY(ef4Var2.f);
            r0();
            this.e.setTranslationY(cm.M(48.0f) + ef4Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((fo0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            p0();
            r0();
        }
    }

    @Override
    public final View X() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.Ki));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.h6));
        hashSet.add(Integer.valueOf(j6c.Ji));
        hashSet.add(Integer.valueOf(j6c.Ii));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final boolean canBeginSlide() {
        return o0(true);
    }

    @Override
    public final a createActionBar(Context context) {
        a createActionBar = super.createActionBar(context);
        createActionBar.setAddToContainer(false);
        return createActionBar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        this.X = false;
        this.W = false;
        this.e0.clear();
        this.d0.b();
        this.f0 = null;
        boolean z = this.V;
        int i3 = this.Q;
        if (i3 == 2) {
            this.I = true;
        } else {
            this.I = !z;
        }
        this.actionBar.setBackgroundColor(0);
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(true);
        boolean isEmpty = TextUtils.isEmpty(this.P);
        boolean z2 = this.T;
        boolean z3 = this.S;
        boolean z4 = this.U;
        if (!isEmpty) {
            this.actionBar.setTitle(this.P);
        } else if (i3 == 2) {
            this.actionBar.setTitle(on6.M0(2131752501, null));
        } else if (z4) {
            this.actionBar.setTitle(on6.M0(2131747963, null));
        } else if (z) {
            int i4 = (this.L > 0L ? 1 : (this.L == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(on6.M0(2131752501, null));
            } else {
                aVar.setTitle(on6.M0(2131749185, null));
            }
        } else {
            int i5 = this.Y;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(on6.M0(2131750764, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(on6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(on6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(on6.M0(2131750688, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(on6.M0(2131747967, null));
                } else {
                    aVar3.setTitle(on6.M0(2131747965, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131747948;
                } else {
                    i = 2131747964;
                }
                aVar4.setTitle(on6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 24));
        this.f = new ky4(context, this.resourceProvider);
        ld ldVar = new ld((byte) 26, context, this);
        this.fragmentView = ldVar;
        ldVar.setFocusableInTouchMode(true);
        ldVar.setDescendantFocusability(131072);
        on5 on5Var = new on5(this, context, this.currentAccount);
        this.h = on5Var;
        on5Var.setDelegate(new kn5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new ln5(this, (byte) 1));
        on5 on5Var2 = this.h;
        this.d0 = on5Var2.b;
        this.e0 = on5Var2.c;
        E0();
        this.f.r.setOnEditorActionListener(new t6(this, (byte) 13));
        this.f.r.setOnKeyListener(new pn5(this, (byte) 0));
        this.f.r.addTextChangedListener(new d7(this, (byte) 26));
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            B0(arrayList, this.n0, this.o0);
        }
        js4 js4Var = new js4(context, null);
        js4Var.setViewType(6);
        js4Var.x = false;
        rkb rkbVar = new rkb(context, js4Var, 1, null);
        this.s = rkbVar;
        rkbVar.addView(js4Var);
        this.s.e(true, false);
        this.s.d.setText(on6.M0(2131747777, null));
        this.r = new ug6(1, false);
        bn9 bn9Var = new bn9(context, null);
        this.n = bn9Var;
        bn9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        bn9 bn9Var2 = this.n;
        vn5 vn5Var = new vn5(this, context);
        this.w = vn5Var;
        bn9Var2.setAdapter(vn5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        bn9 bn9Var3 = this.n;
        if (on6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        bn9Var3.setVerticalScrollbarPosition(i2);
        bn9 bn9Var4 = this.n;
        float f = -this.a;
        ldVar.addView(bn9Var4, zdf.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        ldVar.addView(this.s);
        this.n.setOnItemClickListener(new k0(this, context, (byte) 13));
        this.n.setOnScrollListener(new gs2(this, (byte) 19));
        bn9 bn9Var5 = this.n;
        bn9Var5.a2 = true;
        bn9Var5.b2 = false;
        sx4 sx4Var = new sx4(this.resourceProvider, context, false);
        this.H = sx4Var;
        if (!z2 && !z3 && !z) {
            af0 af0Var = new af0(false);
            af0Var.l = (short) 180;
            af0Var.invalidateSelf();
            this.H.c.setImageDrawable(af0Var);
        } else {
            sx4Var.c.setImageResource(2131231203);
        }
        if (!z4) {
            ldVar.addView(this.H, sx4.b());
        }
        this.H.setOnClickListener(new ln5(this, (byte) 2));
        this.H.e(this.I, false);
        this.H.setContentDescription(on6.M0(2131747860, null));
        if (z4) {
            this.J = new ga1(this, context);
            View view = new View(context);
            m7c.h(j6c.X6, this.resourceProvider, view);
            this.J.addView(view, zdf.d(-1, 1.0f / cm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(cm.M(14.0f), cm.M(14.0f), cm.M(14.0f), cm.M(14.0f));
            this.J.addView(linearLayout, zdf.e(-1, -2, 87));
            f71 f71Var = new f71(this.resourceProvider, context, true);
            f71Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new mq2(2131232652, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) on6.M0(2131749166, null));
            f71Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(f71Var, zdf.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            f71Var.setOnClickListener(new ln5(this, (byte) 3));
            f71 f71Var2 = new f71(this.resourceProvider, context, true);
            f71Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new mq2(2131232654, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) on6.M0(2131749167, null));
            f71Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(f71Var2, zdf.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            f71Var2.setOnClickListener(new ln5(this, (byte) 4));
            ldVar.addView(this.J, zdf.e(-1, -2, 87));
            p0();
        }
        F0();
        dt1 dt1Var = new dt1(this, context);
        this.d = dt1Var;
        ldVar.addView(dt1Var, zdf.e(-1, 0, 48));
        ldVar.addView(this.actionBar);
        ldVar.addView(this.f, zdf.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        ldVar.addView(this.h);
        bn9 bn9Var6 = this.n;
        Objects.requireNonNull(bn9Var6);
        this.v0 = new f2d(bn9Var6, ldVar, new nn5(bn9Var6, (byte) 0));
        this.n.J0(new mn5(this, (byte) 3));
        ea1 ea1Var = new ea1(context, this.parentLayout);
        this.e = ea1Var;
        ((fo0) ea1Var.c).a(false, false);
        ldVar.addView(this.e, zdf.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        View view2 = this.fragmentView;
        kn5 kn5Var = new kn5(this, (byte) 3);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(view2, kn5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.N) {
            vn5 vn5Var = this.w;
            if (vn5Var != null) {
                vn5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = ep7.z5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof fo5) {
                            ((fo5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == v18.T) {
            removeSelfFromStack();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f7));
        arrayList.add(new o7c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.g7));
        arrayList.add(new o7c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.h7));
        arrayList.add(new o7c(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
        arrayList.add(new o7c(this.n, 4, new Class[]{fo5.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.Ji));
        arrayList.add(new o7c(this.n, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.c7));
        arrayList.add(new o7c(this.n, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.d7));
        arrayList.add(new o7c(this.n, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.e7));
        arrayList.add(new o7c(this.h.getSpansContainer(), 0, new Class[]{eo5.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Li));
        arrayList.add(new o7c(this.h.getSpansContainer(), 0, new Class[]{eo5.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Mi));
        arrayList.add(new o7c(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
        arrayList.add(new o7c(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.s6));
        if (this.h0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        jw3 jw3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (jw3Var = this.t0) != null) {
            int M = cm.M(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + cm.M(48.0f) + this.g0;
            RectF rectF = this.x0;
            rectF.set(0.0f, 0.0f, this.fragmentView.getMeasuredWidth(), measuredHeight);
            float f = -M;
            rectF.inset(0.0f, f);
            if (this.J != null) {
                RectF rectF2 = this.y0;
                rectF2.set(0.0f, this.fragmentView.getMeasuredHeight() - this.J.getMeasuredHeight(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                rectF2.inset(0.0f, f);
            }
            if (this.J != null && this.c.e > 0.0f) {
                i = 2;
            } else {
                i = 1;
            }
            jw3Var.g(i, this.w0);
            jw3Var.e(this.v0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public final boolean o0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn5.o0(boolean):boolean");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!o0(z)) {
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onClick(View view) {
        eo5 eo5Var = (eo5) view;
        if (eo5Var.H) {
            this.f0 = null;
            this.h.c(eo5Var);
            F0();
            t0();
            return;
        }
        eo5 eo5Var2 = this.f0;
        if (eo5Var2 != null) {
            eo5Var2.a();
        }
        this.f0 = eo5Var;
        eo5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v18.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.T);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ky4 ky4Var = this.f;
            if (ky4Var != null) {
                ky4Var.updateColors();
            }
            sx4 sx4Var = this.H;
            if (sx4Var != null) {
                sx4Var.updateColors();
            }
            G0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0() {
        int i;
        ga1 ga1Var = this.J;
        if (ga1Var == null) {
            return;
        }
        float f = this.c.e;
        ga1Var.setTranslationY((1.0f - f) * cm.M(12.0f));
        this.J.setAlpha(f);
        ga1 ga1Var2 = this.J;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        ga1Var2.setVisibility(i);
    }

    @Override
    public final void q(cod codVar) {
        this.r0 = codVar.a.f(8).d;
        q0();
    }

    public final void q0() {
        sx4 sx4Var = this.H;
        if (sx4Var != null) {
            sx4Var.setTranslationY(-Math.max(this.q0, this.r0));
        }
    }

    public final void r0() {
        if (this.n.e1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.q0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + cm.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int y = ny6.y(b, this.n.getMeasuredHeight(), (int) ((cm.M(76.0f) + i) * this.c.e));
        Rect rect = this.s0;
        rect.set(0, measuredHeight, measuredWidth, y);
        this.n.setClipBounds(rect);
    }

    public final void s0() {
        int i;
        byte b;
        if (this.U) {
            i = cm.M(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + cm.M(b + 48) + ((int) this.b.f), 0, cm.M(this.a) + this.q0 + i);
        this.s.setPadding(0, 0, 0, this.q0);
    }

    public final void t0() {
        String M0;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        int childCount = this.n.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof fo5) {
                fo5 fo5Var = (fo5) childAt;
                Object object = fo5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            if (this.b0 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            fo5Var.c(z2, true);
                            fo5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.c0 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            fo5Var.c(z, true);
                            fo5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    cu6 cu6Var = this.N;
                    if (cu6Var != null && cu6Var.h(j) >= 0) {
                        fo5Var.c(true, false);
                        fo5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.d0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        fo5Var.c(z3, true);
                        fo5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof og5) {
                this.n.getClass();
                if (RecyclerView.U(childAt) == this.w.w) {
                    og5 og5Var = (og5) childAt;
                    if (this.b0 == null && this.d0.i()) {
                        M0 = "";
                    } else {
                        M0 = on6.M0(2131751416, null);
                    }
                    og5Var.a(M0, new ln5(this, (byte) 0));
                }
            }
        }
    }

    public final void u0(Canvas canvas, RectF rectF, Paint paint) {
        ca5 ca5Var;
        canvas.drawRect(rectF, paint);
        if (hwa.f() && (ca5Var = this.u0) != null) {
            ca5Var.t(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
    }

    public final HashSet v0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.d0.m(); i++) {
            hashSet.add(Long.valueOf(this.d0.j(i)));
        }
        return hashSet;
    }

    public final void w0(Context context, View view, int i) {
        long j;
        String str;
        w41 K;
        boolean z;
        vn5 vn5Var = this.w;
        if (i == vn5Var.x) {
            int i2 = this.currentAccount;
            f6c f6cVar = this.resourceProvider;
            mn5 mn5Var = new mn5(this, (byte) 0);
            ee eeVar = new ee(3, null, context);
            eeVar.r(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new bw0(i2, eeVar, context, f6cVar, mn5Var, (byte) 1));
            return;
        }
        long j2 = this.L;
        if (i == 0 && vn5Var.J != 0 && !vn5Var.n) {
            TLRPC.ChatFull chatFull = this.M;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            fm8 fm8Var = new fm8(context, this, chatFull, this.K, z);
            this.h0 = fm8Var;
            showDialog(fm8Var);
        } else if (view instanceof fo5) {
            fo5 fo5Var = (fo5) view;
            if (fo5Var.r) {
                eo5 eo5Var = this.b0;
                if (eo5Var == null) {
                    eo5 eo5Var2 = new eo5(this.f.r.getContext(), "premium");
                    this.b0 = eo5Var2;
                    this.h.a(eo5Var2);
                    this.b0.setOnClickListener(this);
                } else {
                    this.h.c(eo5Var);
                    this.b0 = null;
                }
                t0();
            } else if (fo5Var.s) {
                eo5 eo5Var3 = this.c0;
                if (eo5Var3 == null) {
                    eo5 eo5Var4 = new eo5(this.f.r.getContext(), "miniapps");
                    this.c0 = eo5Var4;
                    this.h.a(eo5Var4);
                    this.c0.setOnClickListener(this);
                } else {
                    this.h.c(eo5Var3);
                    this.c0 = null;
                }
                t0();
            } else {
                Object object = fo5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                cu6 cu6Var = this.N;
                if (cu6Var == null || cu6Var.h(j) < 0) {
                    if (fo5Var.S) {
                        int i3 = -this.p0;
                        this.p0 = i3;
                        cm.D3(i3, fo5Var, null);
                        uy0.APP_ERROR.a();
                        if (j >= 0) {
                            str = muc.r(ep7.s1(this.currentAccount).X1(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (ep7.s1(this.currentAccount).N3()) {
                            K = d51.b0(this).Q(2131624227, 36, cm.V2(on6.a0(null, null, 2131743282, str)));
                        } else {
                            K = d51.b0(this).K(2131624227, cm.V2(on6.a0(null, null, 2131743282, str)), on6.M0(2131743281, null), new mn5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    eo5 eo5Var5 = (eo5) this.d0.f(j);
                    if (eo5Var5 != null) {
                        this.h.c(eo5Var5);
                    } else {
                        int i4 = this.O;
                        if (i4 == 0 || this.d0.m() != i4) {
                            if (this.Q == 0 && this.d0.m() == getMessagesController().T2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = on6.M0(2131689472, null);
                                ee eeVar2 = alertDialog$Builder.a;
                                eeVar2.V = M0;
                                eeVar2.X = on6.M0(2131744892, null);
                                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                showDialog(eeVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.V && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                d51.b0(this).t(on6.M0(2131753095, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = dg2.w(4, M02);
                                        ee eeVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            eeVar3.V = on6.M0(2131754454, null);
                                            eeVar3.X = on6.M0(2131754453, null);
                                            alertDialog$Builder2.j(on6.M0(2131754459, null), new p34(this, user, (byte) 8));
                                            alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                        } else {
                                            eeVar3.X = on6.M0(2131752541, null);
                                            alertDialog$Builder2.j(on6.M0(2131747437, null), null);
                                        }
                                        showDialog(eeVar3);
                                        return;
                                    }
                                }
                                getMessagesController().j4(user, !this.X, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().b4((TLRPC.Chat) object, !this.X);
                            }
                            eo5 eo5Var6 = new eo5(this.f.r.getContext(), object);
                            this.h.a(eo5Var6);
                            eo5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    F0();
                    if (!this.X && !this.W) {
                        t0();
                    } else {
                        cm.H3(this.f.r);
                    }
                    if (this.f.r.length() > 0) {
                        this.f.r.setText((CharSequence) null);
                    }
                }
            }
        }
    }

    public final void x0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.d0.m(); i2++) {
            arrayList.add(getMessagesController().X1(Long.valueOf(this.d0.j(i2))));
        }
        rn5 rn5Var = this.y;
        if (rn5Var != null) {
            rn5Var.h(i, arrayList);
        }
        finishFragment();
    }

    @Override
    public final void V() {
    }

    @Override
    public final void y() {
    }

    public void y0(HashSet hashSet) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
