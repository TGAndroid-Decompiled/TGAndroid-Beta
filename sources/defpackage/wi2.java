package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateConnectedBot;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class wi2 extends e {
    public static final int V = -2;
    public static final int W = -3;
    public static final int X = -4;
    public static final int Y = -5;
    public static final int Z = -6;
    public static final int a0 = -7;
    public static final int b0 = -8;
    public static final int c0 = -9;
    public static final int d0 = -10;
    public static final int e0 = -11;
    public static final int f0 = -12;
    public static final int g0 = -13;
    public static final int h0 = -14;
    public static final int i0 = -15;
    public static final int j0 = -16;
    public static final int k0 = -17;
    public static final int l0 = -18;
    public static final int m0 = -19;
    public static final int n0 = -20;
    public static final int o0 = -21;
    public String E;
    public int F;
    public final pi2 G;
    public TL_account.connectedBots H;
    public TL_account.TL_connectedBot I;
    public boolean J;
    public TL_account.TL_businessBotRights K;
    public boolean L;
    public boolean M;
    public TLRPC.User N;
    public final LongSparseArray O;
    public int P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public gxa a;
    public vi2 b;
    public pmc c;
    public m6a d;
    public FrameLayout e;
    public EditTextBoldCursor f;
    public View h;
    public b6 n;
    public TextView r;
    public ImageView s;
    public a61 w;
    public boolean x;
    public boolean y;

    public wi2() {
        super(null);
        this.F = 0;
        this.G = new pi2(this, (byte) 4);
        this.K = TL_account.TL_businessBotRights.makeDefault();
        this.N = null;
        this.O = new LongSparseArray();
        this.P = -4;
        this.Q = true;
        this.R = false;
        this.S = false;
    }

    public final void Z(int i, boolean z, final Runnable runnable) {
        if (!this.L && i == h0 && z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = wi6.M0(2131752762, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.W2(wi6.a0(null, null, 2131752763, moc.p(this.N)));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            alertDialog$Builder.j(wi6.M0(2131754269, null), new vd(this) {
                public final wi2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(de deVar2, int i2) {
                    byte b = r3;
                    Runnable runnable2 = runnable;
                    wi2 wi2Var = this.b;
                    switch (b) {
                        case 0:
                            wi2Var.L = true;
                            runnable2.run();
                            return;
                        default:
                            wi2Var.M = true;
                            runnable2.run();
                            return;
                    }
                }
            });
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        } else if (!this.M && z && (i == k0 || i == l0 || i == m0 || i == n0)) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = wi6.M0(2131752762, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            deVar2.U = bm.W2(wi6.a0(null, null, 2131752776, moc.p(this.N)));
            alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
            alertDialog$Builder2.j(wi6.M0(2131754269, null), new vd(this) {
                public final wi2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(de deVar22, int i2) {
                    byte b = r3;
                    Runnable runnable2 = runnable;
                    wi2 wi2Var = this.b;
                    switch (b) {
                        case 0:
                            wi2Var.L = true;
                            runnable2.run();
                            return;
                        default:
                            wi2Var.M = true;
                            runnable2.run();
                            return;
                    }
                }
            });
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
        } else {
            runnable.run();
        }
    }

    public final void a0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(b0(), z);
    }

    public final boolean b0() {
        boolean z;
        boolean z2;
        long j;
        a61 a61Var;
        if (this.U) {
            TLRPC.User user = this.N;
            if (user != null) {
                z = true;
            } else {
                z = false;
            }
            TL_account.TL_connectedBot tL_connectedBot = this.I;
            if (tL_connectedBot != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                long j2 = 0;
                if (user == null) {
                    j = 0;
                } else {
                    j = user.id;
                }
                if (tL_connectedBot != null) {
                    j2 = tL_connectedBot.bot_id;
                }
                if (j != j2 || (user != null && (!this.K.equals(tL_connectedBot.rights) || ((a61Var = this.w) != null && a61Var.g())))) {
                }
            }
            return true;
        }
        return false;
    }

    public final void c0(TLObject tLObject) {
        pk7.u1(this.currentAccount).b4((TLRPC.Updates) tLObject, false);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131752758, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 0));
        this.a = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        new LinearLayout(getParentActivity()).setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
        this.f = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        r1c.D(this.f, p0c.B6, null);
        EditTextBoldCursor editTextBoldCursor2 = this.f;
        int i4 = p0c.A6;
        r1c.X(editTextBoldCursor2, i4, null);
        this.f.setBackgroundDrawable(null);
        this.f.setMaxLines(1);
        this.f.setLines(1);
        this.f.setPadding(0, 0, 0, 0);
        this.f.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor3 = this.f;
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor3.setGravity(i | 48);
        this.f.setInputType(180224);
        this.f.setImeOptions(6);
        this.f.setHint(wi6.M0(2131752791, null));
        r1c.v(this.f, i4, null);
        this.f.setCursorSize(bm.M(19.0f));
        this.f.setCursorWidth(1.5f);
        this.f.setOnEditorActionListener(new t6(this, (byte) 8));
        this.f.addTextChangedListener(new d7(this, (byte) 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        frameLayout2.addView(this.f, n6f.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.e;
        int i5 = p0c.X5;
        r1c.h(i5, getResourceProvider(), frameLayout3);
        View view = new View(context);
        this.h = view;
        r1c.h(p0c.X6, getResourceProvider(), view);
        FrameLayout frameLayout4 = this.e;
        View view2 = this.h;
        float f = 1.0f / bm.p;
        boolean z = wi6.a0;
        if (z) {
            i2 = 0;
        } else {
            i2 = 21;
        }
        float f2 = i2;
        if (z) {
            i3 = 21;
        } else {
            i3 = 0;
        }
        frameLayout4.addView(view2, n6f.d(-1, f, 87, f2, 0.0f, i3, 0.0f));
        b6 b6Var = new b6(context, (byte) 6);
        this.n = b6Var;
        r1c.h(i5, getResourceProvider(), b6Var);
        TextView textView = new TextView(context);
        this.r = textView;
        textView.setText(wi6.M0(2131752786, null));
        this.r.setTextSize(1, 14.0f);
        TextView textView2 = this.r;
        int i6 = p0c.t6;
        r1c.X(textView2, i6, getResourceProvider());
        this.n.addView(this.r, n6f.e(-2, -2, 17));
        this.s = new ImageView(context);
        vi2 vi2Var = new vi2(getThemedColor(i6));
        this.s.setScaleType(ImageView.ScaleType.CENTER);
        this.s.setImageDrawable(vi2Var);
        this.b = vi2Var;
        this.n.addView(this.s, n6f.e(-2, -2, 17));
        this.s.setAlpha(0.0f);
        this.s.setTranslationY(bm.M(8.0f));
        m6a m6aVar = new m6a(true);
        this.d = m6aVar;
        m6aVar.a = new mnd(this, (byte) 21);
        a61 a61Var = new a61(this, new pi2(this, (byte) 3));
        this.w = a61Var;
        TL_account.TL_connectedBot tL_connectedBot = this.I;
        if (tL_connectedBot == null) {
            tL_businessBotRecipients = null;
        } else {
            tL_businessBotRecipients = tL_connectedBot.recipients;
        }
        a61Var.i(tL_businessBotRecipients);
        pmc pmcVar = new pmc(this, new ka2(this, (byte) 5), new si2(this, (byte) 3), null);
        this.c = pmcVar;
        pmcVar.z1();
        this.c.setSectionsDrawBackground(true);
        pmc pmcVar2 = this.c;
        pmcVar2.g3.r = false;
        frameLayout.addView(pmcVar2, n6f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        e T;
        if (tL_error != null) {
            this.a.b(false);
            j41.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            this.a.b(false);
            m0c.x(null, 2131743356, j41.b0(this), null);
        } else {
            if (tLObject instanceof TLRPC.Updates) {
                Utilities.d.b(new jc2(this, tLObject, (byte) 16));
            }
            int i = iArr[0] + 1;
            iArr[0] = i;
            if (i == arrayList.size()) {
                e51.a(this.currentAccount).b();
                pk7 messagesController = getMessagesController();
                messagesController.k1.clear();
                messagesController.r1.clear();
                finishFragment();
                if (z && user != null) {
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        j41.b0(T2).Q(2131623990, 36, wi6.a0(null, null, 2131752792, moc.r(user))).j();
                    }
                } else if (user != null && (T = LaunchActivity.T()) != null) {
                    j41.b0(T).Q(2131623990, 36, wi6.a0(null, null, 2131752759, moc.r(user))).j();
                }
            }
        }
    }

    public final void e0(ykc ykcVar, final View view) {
        if (ykcVar.g && !this.w.h(ykcVar)) {
            int i = ykcVar.d;
            if (i == -1) {
                a61 a61Var = this.w;
                this.J = true;
                a61Var.h = true;
                this.c.g3.O(true);
                a0(true);
            } else if (i == V) {
                a61 a61Var2 = this.w;
                this.J = false;
                a61Var2.h = false;
                this.c.g3.O(true);
                a0(true);
            } else if (i == W) {
                this.N = null;
                this.c.g3.O(true);
                a0(true);
            } else if (ykcVar.a == 13) {
                TLRPC.User user = (TLRPC.User) this.O.get(ykcVar.y);
                if (user != null) {
                    if (!user.bot_business) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        String M0 = wi6.M0(2131752784, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = bm.W2(wi6.M0(2131752785, null));
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        showDialog(deVar);
                        return;
                    }
                    this.N = user;
                    bm.x1(this.f);
                    this.c.g3.O(true);
                    a0(true);
                }
            } else if (i == X) {
                boolean z = !this.Q;
                this.Q = z;
                ((jxb) view).setChecked(z);
                this.c.g3.O(true);
            } else if (i == Y) {
                int i2 = -this.P;
                this.P = i2;
                bm.E3(i2, view, null);
            } else if (i == Z) {
                TL_account.TL_businessBotRights tL_businessBotRights = this.K;
                boolean z2 = !tL_businessBotRights.reply;
                tL_businessBotRights.reply = z2;
                ((dj2) view).c(z2, true);
                this.c.g3.O(true);
                a0(true);
            } else if (i == a0) {
                TL_account.TL_businessBotRights tL_businessBotRights2 = this.K;
                boolean z3 = !tL_businessBotRights2.read_messages;
                tL_businessBotRights2.read_messages = z3;
                ((dj2) view).c(z3, true);
                this.c.g3.O(true);
                a0(true);
            } else if (i == b0) {
                TL_account.TL_businessBotRights tL_businessBotRights3 = this.K;
                boolean z4 = !tL_businessBotRights3.delete_sent_messages;
                tL_businessBotRights3.delete_sent_messages = z4;
                ((dj2) view).c(z4, true);
                this.c.g3.O(true);
                a0(true);
            } else if (i == c0) {
                TL_account.TL_businessBotRights tL_businessBotRights4 = this.K;
                boolean z5 = !tL_businessBotRights4.delete_received_messages;
                tL_businessBotRights4.delete_received_messages = z5;
                ((dj2) view).c(z5, true);
                this.c.g3.O(true);
                a0(true);
            } else if (i == d0) {
                boolean z6 = !this.R;
                this.R = z6;
                ((jxb) view).setChecked(z6);
                this.c.g3.O(true);
            } else if (i == e0) {
                TL_account.TL_businessBotRights tL_businessBotRights5 = this.K;
                boolean z7 = !tL_businessBotRights5.edit_name;
                tL_businessBotRights5.edit_name = z7;
                ((dj2) view).c(z7, true);
                this.c.g3.O(true);
                a0(true);
            } else if (i == f0) {
                TL_account.TL_businessBotRights tL_businessBotRights6 = this.K;
                boolean z8 = !tL_businessBotRights6.edit_bio;
                tL_businessBotRights6.edit_bio = z8;
                ((dj2) view).c(z8, true);
                this.c.g3.O(true);
                a0(true);
            } else if (i == g0) {
                TL_account.TL_businessBotRights tL_businessBotRights7 = this.K;
                boolean z9 = !tL_businessBotRights7.edit_profile_photo;
                tL_businessBotRights7.edit_profile_photo = z9;
                ((dj2) view).c(z9, true);
                this.c.g3.O(true);
                a0(true);
            } else if (i == h0) {
                Z(i, !this.K.edit_username, new Runnable(this) {
                    public final wi2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        wi2 wi2Var = this.b;
                        wi2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = wi2Var.K;
                                boolean z10 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z10;
                                ((dj2) view2).c(z10, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = wi2Var.K;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((dj2) view2).c(z11, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = wi2Var.K;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((dj2) view2).c(z12, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = wi2Var.K;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((dj2) view2).c(z13, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = wi2Var.K;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((dj2) view2).c(z14, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = wi2Var.K;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((dj2) view2).c(z15, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                        }
                    }
                });
            } else if (i == i0) {
                boolean z10 = !this.S;
                this.S = z10;
                ((jxb) view).setChecked(z10);
                this.c.g3.O(true);
            } else if (i == j0) {
                Z(i, !this.K.view_gifts, new Runnable(this) {
                    public final wi2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        wi2 wi2Var = this.b;
                        wi2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = wi2Var.K;
                                boolean z102 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z102;
                                ((dj2) view2).c(z102, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = wi2Var.K;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((dj2) view2).c(z11, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = wi2Var.K;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((dj2) view2).c(z12, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = wi2Var.K;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((dj2) view2).c(z13, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = wi2Var.K;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((dj2) view2).c(z14, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = wi2Var.K;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((dj2) view2).c(z15, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                        }
                    }
                });
            } else if (i == k0) {
                Z(i, !this.K.sell_gifts, new Runnable(this) {
                    public final wi2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        wi2 wi2Var = this.b;
                        wi2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = wi2Var.K;
                                boolean z102 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z102;
                                ((dj2) view2).c(z102, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = wi2Var.K;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((dj2) view2).c(z11, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = wi2Var.K;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((dj2) view2).c(z12, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = wi2Var.K;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((dj2) view2).c(z13, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = wi2Var.K;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((dj2) view2).c(z14, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = wi2Var.K;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((dj2) view2).c(z15, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                        }
                    }
                });
            } else if (i == l0) {
                Z(i, !this.K.change_gift_settings, new Runnable(this) {
                    public final wi2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        wi2 wi2Var = this.b;
                        wi2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = wi2Var.K;
                                boolean z102 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z102;
                                ((dj2) view2).c(z102, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = wi2Var.K;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((dj2) view2).c(z11, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = wi2Var.K;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((dj2) view2).c(z12, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = wi2Var.K;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((dj2) view2).c(z13, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = wi2Var.K;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((dj2) view2).c(z14, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = wi2Var.K;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((dj2) view2).c(z15, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                        }
                    }
                });
            } else if (i == m0) {
                Z(i, !this.K.transfer_and_upgrade_gifts, new Runnable(this) {
                    public final wi2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        wi2 wi2Var = this.b;
                        wi2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = wi2Var.K;
                                boolean z102 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z102;
                                ((dj2) view2).c(z102, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = wi2Var.K;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((dj2) view2).c(z11, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = wi2Var.K;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((dj2) view2).c(z12, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = wi2Var.K;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((dj2) view2).c(z13, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = wi2Var.K;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((dj2) view2).c(z14, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = wi2Var.K;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((dj2) view2).c(z15, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                        }
                    }
                });
            } else if (i == n0) {
                Z(i, !this.K.transfer_stars, new Runnable(this) {
                    public final wi2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        wi2 wi2Var = this.b;
                        wi2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = wi2Var.K;
                                boolean z102 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z102;
                                ((dj2) view2).c(z102, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = wi2Var.K;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((dj2) view2).c(z11, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = wi2Var.K;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((dj2) view2).c(z12, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = wi2Var.K;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((dj2) view2).c(z13, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = wi2Var.K;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((dj2) view2).c(z14, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = wi2Var.K;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((dj2) view2).c(z15, true);
                                wi2Var.c.g3.O(true);
                                wi2Var.a0(true);
                                return;
                        }
                    }
                });
            } else if (i == o0) {
                Z(i, !this.K.manage_stories, new pi2(this, (byte) 0));
            }
        }
    }

    public final void f0() {
        boolean z;
        TLRPC.User user;
        TL_account.TL_connectedBot tL_connectedBot;
        if (!this.a.y.f) {
            if (!b0()) {
                finishFragment();
            } else if (this.w.k(this.c)) {
                TLRPC.User user2 = this.N;
                if (user2 != null && ((tL_connectedBot = this.I) == null || tL_connectedBot.bot_id != user2.id)) {
                    z = true;
                } else {
                    z = false;
                }
                ArrayList arrayList = new ArrayList();
                TL_account.TL_connectedBot tL_connectedBot2 = this.I;
                if (tL_connectedBot2 != null && ((user = this.N) == null || tL_connectedBot2.bot_id != user.id)) {
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot.deleted = true;
                    tLMethod_account_updateConnectedBot.bot = getMessagesController().q1(this.I.bot_id);
                    tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    arrayList.add(tLMethod_account_updateConnectedBot);
                }
                if (this.N != null) {
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot2 = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot2.deleted = false;
                    tLMethod_account_updateConnectedBot2.rights = this.K;
                    tLMethod_account_updateConnectedBot2.bot = getMessagesController().s1(this.N);
                    tLMethod_account_updateConnectedBot2.recipients = this.w.b();
                    arrayList.add(tLMethod_account_updateConnectedBot2);
                    TL_account.TL_connectedBot tL_connectedBot3 = this.I;
                    if (tL_connectedBot3 != null) {
                        tL_connectedBot3.bot_id = this.N.id;
                        tL_connectedBot3.recipients = this.w.c();
                        this.I.rights = this.K;
                    }
                }
                if (arrayList.isEmpty()) {
                    finishFragment();
                    return;
                }
                int[] iArr = {0};
                for (int i = 0; i < arrayList.size(); i++) {
                    getConnectionsManager().sendRequest((TLMethod) arrayList.get(i), new qi2(this, iArr, arrayList, z, user2, (byte) 0));
                }
            }
        }
    }

    public final void g0() {
        boolean z;
        float f;
        float f2;
        boolean z2 = this.x;
        boolean e = this.d.e();
        boolean z3 = true;
        LongSparseArray longSparseArray = this.O;
        if (!e && !this.y && longSparseArray.size() <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (z2 != z) {
            if (!this.d.e() && !this.y && longSparseArray.size() <= 0) {
                z3 = false;
            }
            this.x = z3;
            ViewPropertyAnimator animate = this.r.animate();
            float f3 = 1.0f;
            float f4 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z3) {
                f2 = -bm.M(8.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = alpha.translationY(f2).setDuration(320L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).start();
            ViewPropertyAnimator animate2 = this.s.animate();
            if (!z3) {
                f3 = 0.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f3);
            if (!z3) {
                f4 = bm.M(8.0f);
            }
            alpha2.translationY(f4).setDuration(320L).setInterpolator(a73Var).start();
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (b0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = wi6.M0(2131743312, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131752761, null);
                alertDialog$Builder.j(wi6.M0(2131754201, null), new si2(this, (byte) 0));
                alertDialog$Builder.g(wi6.M0(2131747173, null), new si2(this, (byte) 1));
                showDialog(deVar);
                return false;
            }
        } else if (this.N != null || b0() || (this.d.d.isEmpty() && this.d.e.isEmpty())) {
            return super.onBackPressed(z);
        } else {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = wi6.M0(2131752787, null);
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                deVar2.U = wi6.M0(2131752788, null);
                alertDialog$Builder2.j(wi6.M0(2131752789, null), new si2(this, (byte) 2));
                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                showDialog(deVar2);
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        if (!this.T && !this.U) {
            this.T = true;
            e51.a(this.currentAccount).c(new ah2(this, (byte) 25));
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            vi2 vi2Var = this.b;
            if (vi2Var != null) {
                vi2Var.b(getThemedColor(p0c.t6));
                ImageView imageView = this.s;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
