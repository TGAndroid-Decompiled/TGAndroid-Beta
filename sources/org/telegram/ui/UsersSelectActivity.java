package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.UsersSelectActivity;
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements uv7, View.OnClickListener {
    public int H;
    public pm I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public xo6 S;
    public ArrayList T;
    public pj5 U;
    public int V;
    public int W;
    public he a;
    public p7f b;
    public l7 c;
    public kf9 d;
    public kp4 e;
    public gj5 f;
    public o7f h;
    public m7f n;
    public qu4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new xo6();
        this.T = new ArrayList();
        this.N = z;
        this.O = i;
        this.P = arrayList;
        this.y = (byte) 0;
        this.K = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.Ki));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.h6));
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        Object O0;
        int i3;
        float f;
        float f2;
        this.R = false;
        this.Q = false;
        this.T.clear();
        this.S.b();
        this.U = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            frameLayout.a = true;
            frameLayout.b = nm.M(8.0f);
            vo voVar = new vo(parentActivity, true, true, true);
            frameLayout.c = voVar;
            int i4 = aje.u8;
            cke.U(voVar, i4, null);
            voVar.setTextSize(nm.M(18.0f));
            voVar.setGravity(3);
            voVar.setTypeface(nm.o());
            voVar.setPadding(0, nm.M(6.0f), 0, nm.M(12.0f));
            frameLayout.addView(voVar);
            vo voVar2 = new vo(parentActivity, true, true, true);
            frameLayout.d = voVar2;
            voVar2.setTag(Integer.valueOf(aje.v8));
            cke.U(voVar2, i4, null);
            voVar2.setTextSize(nm.M(14.0f));
            voVar2.setGravity(3);
            voVar2.setPadding(0, 0, nm.M(10.0f), 0);
            frameLayout.addView(voVar2);
            voVar.getDrawable().K = true;
            voVar2.getDrawable().K = true;
            h63 h63Var = h63.f;
            voVar.b(1.0f, 150L, h63Var);
            voVar2.b(1.0f, 150L, h63Var);
            frameLayout.setClipChildren(false);
            this.I = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = ki6.a0;
            if (z) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            if (z) {
                f2 = 64.0f;
            } else {
                f2 = 0.0f;
            }
            aVar.addView((View) frameLayout, nqh.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.N;
        if (b != 0 && b != 2) {
            if (b == 1) {
                l0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(ki6.M0(2131750728, null));
            } else {
                aVar2.setTitle(ki6.M0(2131750652, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new y4f(this, (byte) 3));
        t8 t8Var = new t8(this, context, (byte) 1);
        this.fragmentView = t8Var;
        he heVar = new he(this, context, (byte) 6);
        this.a = heVar;
        heVar.setVerticalScrollBarEnabled(false);
        nm.z3(this.a, aje.v0(null, aje.X5, false));
        t8Var.addView(this.a);
        p7f p7fVar = new p7f(this, context);
        this.b = p7fVar;
        this.a.addView(p7fVar, nqh.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b2) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        nm.J3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.k0();
                        return;
                }
            }
        });
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        cke.A(this.c, aje.Gi, null);
        cke.X(this.c, aje.A6, null);
        cke.v(this.c, aje.Hi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | 176);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        l7 l7Var3 = this.c;
        int i5 = 5;
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(ki6.M0(2131745330, null));
        this.c.setCustomSelectionActionModeCallback(new l78((byte) 4));
        this.c.setOnKeyListener(new cj5(this, (byte) 1));
        this.c.addTextChangedListener(new e2f(this, (byte) 2));
        kp4 kp4Var = new kp4(context, null);
        this.e = kp4Var;
        kp4Var.setViewType(10);
        kp4 kp4Var2 = this.e;
        kp4Var2.x = false;
        kp4Var2.setItemsCount(3);
        kp4 kp4Var3 = this.e;
        int i6 = aje.A8;
        int i7 = aje.c6;
        kp4Var3.e(i6, i7, i7);
        t8Var.addView(this.e);
        gj5 gj5Var = new gj5(context, this.e, 1, null, (byte) 2);
        this.f = gj5Var;
        gj5Var.e(hx2.r(this.currentAccount).y(), true);
        this.f.d.setText(ki6.M0(2131747792, null));
        t8Var.addView(this.f);
        tb6 tb6Var = new tb6(1, false);
        kf9 kf9Var = new kf9(context, null);
        this.d = kf9Var;
        kf9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        kf9 kf9Var2 = this.d;
        o7f o7fVar = new o7f(this, context);
        this.h = o7fVar;
        kf9Var2.setAdapter(o7fVar);
        this.d.setLayoutManager(tb6Var);
        this.d.setVerticalScrollBarEnabled(false);
        kf9 kf9Var3 = this.d;
        if (ki6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        kf9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new tj3((byte) 17));
        t8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new hsa(this, (byte) 20));
        this.s = qu4.b();
        qu4 qu4Var = new qu4(this.resourceProvider, context, false);
        this.r = qu4Var;
        qu4Var.setImageResource(2131231204);
        t8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b2) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        nm.J3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.k0();
                        return;
                }
            }
        });
        this.r.setContentDescription(ki6.M0(2131747819, null));
        if (!z2) {
            i5 = 3;
        }
        for (int i8 = 1; i8 <= i5; i8++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i8 == 1) {
                    str = "existing_chats";
                    i3 = 1;
                } else if (i8 == 2 && !this.M) {
                    str = "new_chats";
                    i3 = 2;
                } else {
                    if (i8 == (!this.M ? 1 : 0) + 2) {
                        str = "contacts";
                        i3 = 4;
                    }
                    i3 = 8;
                }
            } else if (z2) {
                if (i8 == 1) {
                    int i9 = gj7.A5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = gj7.A5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = gj7.A5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = gj7.A5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = gj7.A5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = gj7.A5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = gj7.A5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = gj7.A5;
                str = "archived";
                i3 = 128;
            }
            if ((this.O & i3) != 0) {
                pj5 pj5Var = new pj5(this.c.getContext(), str);
                this.b.a(pj5Var, false);
                pj5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                Long l = (Long) arrayList.get(i17);
                if (l.longValue() > 0) {
                    O0 = getMessagesController().b2(l);
                } else {
                    O0 = getMessagesController().O0(Long.valueOf(-l.longValue()));
                }
                if (O0 != null) {
                    pj5 pj5Var2 = new pj5(this.c.getContext(), O0);
                    this.b.a(pj5Var2, false);
                    pj5Var2.setOnClickListener(this);
                }
            }
        }
        l0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.N) {
            gj5 gj5Var = this.f;
            if (gj5Var != null) {
                gj5Var.e(false, true);
            }
            o7f o7fVar = this.h;
            if (o7fVar != null) {
                o7fVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = gj7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof qj5) {
                            ((qj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == yv7.T) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.H;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f7));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.g7));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.h7));
        arrayList.add(new eke(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Gi));
        arrayList.add(new eke(this.d, 4, new Class[]{qj5.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.Ji));
        arrayList.add(new eke(this.d, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.c7));
        arrayList.add(new eke(this.d, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.d7));
        arrayList.add(new eke(this.d, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.e7));
        arrayList.add(new eke(this.b, 0, new Class[]{pj5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Li));
        arrayList.add(new eke(this.b, 0, new Class[]{pj5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Mi));
        return arrayList;
    }

    public final void i0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.i0():void");
    }

    public final void j0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.j0(android.content.Context, android.view.View, int):void");
    }

    public final void k0() {
        xo6 xo6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < xo6Var.m(); i++) {
            if (xo6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(xo6Var.j(i)));
            }
        }
        m7f m7fVar = this.n;
        if (m7fVar != null) {
            m7fVar.a(this.O, arrayList);
        }
        finishFragment();
    }

    public final void l0() {
        fu2 fu2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                fu2Var = getMessagesController().r4.s1;
            } else {
                fu2Var = getMessagesController().r4.r1;
            }
            int f = fu2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(ki6.a0("MembersCountZero", null, 2131748258, ki6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(ki6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            pm pmVar = this.I;
            if (i2 == 0) {
                pmVar.getTitle().c(ki6.M0(2131745224, null), true, true);
                int i3 = this.W;
                pm pmVar2 = this.I;
                if (i3 > 0) {
                    pmVar2.getSubtitleTextView().c(ki6.M0(2131745223, null), true, true);
                    return;
                } else {
                    pmVar2.getSubtitleTextView().c(ki6.M0(2131745221, null), true, true);
                    return;
                }
            }
            vo title = pmVar.getTitle();
            int i4 = this.x;
            title.setText(ki6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            pm pmVar3 = this.I;
            if (i5 > 0) {
                pmVar3.getSubtitleTextView().setText(ki6.M0(2131745222, null));
            } else {
                pmVar3.getSubtitleTextView().setText(ki6.M0(2131745220, null));
            }
        }
    }

    @Override
    public final void onClick(View view) {
        pj5 pj5Var = (pj5) view;
        if (pj5Var.H) {
            this.U = null;
            this.b.b(pj5Var);
            if (this.y == 2) {
                if (pj5Var.getUid() == -9223372036854775800L) {
                    this.O &= -2;
                } else if (pj5Var.getUid() == -9223372036854775799L) {
                    this.O &= -3;
                } else if (pj5Var.getUid() == Long.MIN_VALUE) {
                    this.O &= -5;
                } else if (pj5Var.getUid() == -9223372036854775807L) {
                    this.O &= -9;
                }
            } else if (pj5Var.getUid() == Long.MIN_VALUE) {
                int i = this.O;
                int i2 = gj7.A5;
                this.O = i & (-2);
            } else if (pj5Var.getUid() == -9223372036854775807L) {
                int i3 = this.O;
                int i4 = gj7.A5;
                this.O = i3 & (-3);
            } else if (pj5Var.getUid() == -9223372036854775806L) {
                int i5 = this.O;
                int i6 = gj7.A5;
                this.O = i5 & (-5);
            } else if (pj5Var.getUid() == -9223372036854775805L) {
                int i7 = this.O;
                int i8 = gj7.A5;
                this.O = i7 & (-9);
            } else if (pj5Var.getUid() == -9223372036854775804L) {
                int i9 = this.O;
                int i10 = gj7.A5;
                this.O = i9 & (-17);
            } else if (pj5Var.getUid() == -9223372036854775803L) {
                int i11 = this.O;
                int i12 = gj7.A5;
                this.O = i11 & (-33);
            } else if (pj5Var.getUid() == -9223372036854775802L) {
                int i13 = this.O;
                int i14 = gj7.A5;
                this.O = i13 & (-65);
            } else if (pj5Var.getUid() == -9223372036854775801L) {
                int i15 = this.O;
                int i16 = gj7.A5;
                this.O = i15 & (-129);
            }
            l0();
            i0();
            return;
        }
        pj5 pj5Var2 = this.U;
        if (pj5Var2 != null) {
            pj5Var2.a();
        }
        this.U = pj5Var;
        pj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.N);
        yv7.f(this.currentAccount).b(this, 2);
        yv7.f(this.currentAccount).b(this, yv7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.N);
        yv7.f(this.currentAccount).n(this, 2);
        yv7.f(this.currentAccount).n(this, yv7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                cke.l(l7Var, 34, aje.Gi, null);
                cke.v(this.c, aje.Hi, null);
            }
            kf9 kf9Var = this.d;
            if (kf9Var != null) {
                kf9Var.F1();
            }
            he heVar = this.a;
            if (heVar != null) {
                nm.z3(heVar, aje.v0(null, aje.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof pj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        p7f p7fVar = this.b;
        if (p7fVar != null) {
            p7fVar.requestLayout();
        }
    }
}
