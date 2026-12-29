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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements ax7, View.OnClickListener {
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
    public sp6 S;
    public ArrayList T;
    public rj5 U;
    public int V;
    public int W;
    public he a;
    public hbf b;
    public l7 c;
    public ch9 d;
    public lp4 e;
    public ij5 f;
    public gbf h;
    public ebf n;
    public ru4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new sp6();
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
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.Ki));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.h6));
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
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
            int i4 = yle.u8;
            ane.U(voVar, i4, null);
            voVar.setTextSize(nm.M(18.0f));
            voVar.setGravity(3);
            voVar.setTypeface(nm.o());
            voVar.setPadding(0, nm.M(6.0f), 0, nm.M(12.0f));
            frameLayout.addView(voVar);
            vo voVar2 = new vo(parentActivity, true, true, true);
            frameLayout.d = voVar2;
            voVar2.setTag(Integer.valueOf(yle.v8));
            ane.U(voVar2, i4, null);
            voVar2.setTextSize(nm.M(14.0f));
            voVar2.setGravity(3);
            voVar2.setPadding(0, 0, nm.M(10.0f), 0);
            frameLayout.addView(voVar2);
            voVar.getDrawable().K = true;
            voVar2.getDrawable().K = true;
            i63 i63Var = i63.f;
            voVar.b(1.0f, 150L, i63Var);
            voVar2.b(1.0f, 150L, i63Var);
            frameLayout.setClipChildren(false);
            this.I = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = fj6.a0;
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
            aVar.addView((View) frameLayout, euh.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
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
                aVar2.setTitle(fj6.M0(2131750728, null));
            } else {
                aVar2.setTitle(fj6.M0(2131750652, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new h8f(this, (byte) 4));
        t8 t8Var = new t8(this, context, (byte) 1);
        this.fragmentView = t8Var;
        he heVar = new he(this, context, (byte) 6);
        this.a = heVar;
        heVar.setVerticalScrollBarEnabled(false);
        nm.z3(this.a, yle.v0(null, yle.X5, false));
        t8Var.addView(this.a);
        hbf hbfVar = new hbf(this, context);
        this.b = hbfVar;
        this.a.addView(hbfVar, euh.c(-2.0f, -1));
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
        ane.A(this.c, yle.Gi, null);
        ane.X(this.c, yle.A6, null);
        ane.v(this.c, yle.Hi, null);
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
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(fj6.M0(2131745297, null));
        this.c.setCustomSelectionActionModeCallback(new d98((byte) 4));
        this.c.setOnKeyListener(new ej5(this, (byte) 1));
        this.c.addTextChangedListener(new w5f(this, (byte) 2));
        lp4 lp4Var = new lp4(context, null);
        this.e = lp4Var;
        lp4Var.setViewType(10);
        lp4 lp4Var2 = this.e;
        lp4Var2.x = false;
        lp4Var2.setItemsCount(3);
        lp4 lp4Var3 = this.e;
        int i6 = yle.A8;
        int i7 = yle.c6;
        lp4Var3.e(i6, i7, i7);
        t8Var.addView(this.e);
        ij5 ij5Var = new ij5(context, this.e, 1, null, (byte) 2);
        this.f = ij5Var;
        ij5Var.e(jx2.r(this.currentAccount).y(), true);
        this.f.d.setText(fj6.M0(2131747759, null));
        t8Var.addView(this.f);
        xb6 xb6Var = new xb6(1, false);
        ch9 ch9Var = new ch9(context, null);
        this.d = ch9Var;
        ch9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ch9 ch9Var2 = this.d;
        gbf gbfVar = new gbf(this, context);
        this.h = gbfVar;
        ch9Var2.setAdapter(gbfVar);
        this.d.setLayoutManager(xb6Var);
        this.d.setVerticalScrollBarEnabled(false);
        ch9 ch9Var3 = this.d;
        if (fj6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        ch9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new uj3((byte) 17));
        t8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new aua(this, (byte) 20));
        this.s = ru4.b();
        ru4 ru4Var = new ru4(this.resourceProvider, context, false);
        this.r = ru4Var;
        ru4Var.setImageResource(2131231204);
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
        this.r.setContentDescription(fj6.M0(2131747786, null));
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
                    int i9 = mk7.A5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = mk7.A5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = mk7.A5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = mk7.A5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = mk7.A5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = mk7.A5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = mk7.A5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = mk7.A5;
                str = "archived";
                i3 = 128;
            }
            if ((this.O & i3) != 0) {
                rj5 rj5Var = new rj5(this.c.getContext(), str);
                this.b.a(rj5Var, false);
                rj5Var.setOnClickListener(this);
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
                    rj5 rj5Var2 = new rj5(this.c.getContext(), O0);
                    this.b.a(rj5Var2, false);
                    rj5Var2.setOnClickListener(this);
                }
            }
        }
        l0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.N) {
            ij5 ij5Var = this.f;
            if (ij5Var != null) {
                ij5Var.e(false, true);
            }
            gbf gbfVar = this.h;
            if (gbfVar != null) {
                gbfVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = mk7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof sj5) {
                            ((sj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ex7.T) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.H;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f7));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.g7));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.h7));
        arrayList.add(new cne(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Gi));
        arrayList.add(new cne(this.d, 4, new Class[]{sj5.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.Ji));
        arrayList.add(new cne(this.d, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.c7));
        arrayList.add(new cne(this.d, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.d7));
        arrayList.add(new cne(this.d, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.e7));
        arrayList.add(new cne(this.b, 0, new Class[]{rj5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Li));
        arrayList.add(new cne(this.b, 0, new Class[]{rj5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Mi));
        return arrayList;
    }

    public final void i0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.i0():void");
    }

    public final void j0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.j0(android.content.Context, android.view.View, int):void");
    }

    public final void k0() {
        sp6 sp6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < sp6Var.m(); i++) {
            if (sp6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(sp6Var.j(i)));
            }
        }
        ebf ebfVar = this.n;
        if (ebfVar != null) {
            ebfVar.a(this.O, arrayList);
        }
        finishFragment();
    }

    public final void l0() {
        gu2 gu2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                gu2Var = getMessagesController().r4.u1;
            } else {
                gu2Var = getMessagesController().r4.t1;
            }
            int f = gu2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(fj6.a0("MembersCountZero", null, 2131748225, fj6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(fj6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            pm pmVar = this.I;
            if (i2 == 0) {
                pmVar.getTitle().c(fj6.M0(2131745191, null), true, true);
                int i3 = this.W;
                pm pmVar2 = this.I;
                if (i3 > 0) {
                    pmVar2.getSubtitleTextView().c(fj6.M0(2131745190, null), true, true);
                    return;
                } else {
                    pmVar2.getSubtitleTextView().c(fj6.M0(2131745188, null), true, true);
                    return;
                }
            }
            vo title = pmVar.getTitle();
            int i4 = this.x;
            title.setText(fj6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            pm pmVar3 = this.I;
            if (i5 > 0) {
                pmVar3.getSubtitleTextView().setText(fj6.M0(2131745189, null));
            } else {
                pmVar3.getSubtitleTextView().setText(fj6.M0(2131745187, null));
            }
        }
    }

    @Override
    public final void onClick(View view) {
        rj5 rj5Var = (rj5) view;
        if (rj5Var.H) {
            this.U = null;
            this.b.b(rj5Var);
            if (this.y == 2) {
                if (rj5Var.getUid() == -9223372036854775800L) {
                    this.O &= -2;
                } else if (rj5Var.getUid() == -9223372036854775799L) {
                    this.O &= -3;
                } else if (rj5Var.getUid() == Long.MIN_VALUE) {
                    this.O &= -5;
                } else if (rj5Var.getUid() == -9223372036854775807L) {
                    this.O &= -9;
                }
            } else if (rj5Var.getUid() == Long.MIN_VALUE) {
                int i = this.O;
                int i2 = mk7.A5;
                this.O = i & (-2);
            } else if (rj5Var.getUid() == -9223372036854775807L) {
                int i3 = this.O;
                int i4 = mk7.A5;
                this.O = i3 & (-3);
            } else if (rj5Var.getUid() == -9223372036854775806L) {
                int i5 = this.O;
                int i6 = mk7.A5;
                this.O = i5 & (-5);
            } else if (rj5Var.getUid() == -9223372036854775805L) {
                int i7 = this.O;
                int i8 = mk7.A5;
                this.O = i7 & (-9);
            } else if (rj5Var.getUid() == -9223372036854775804L) {
                int i9 = this.O;
                int i10 = mk7.A5;
                this.O = i9 & (-17);
            } else if (rj5Var.getUid() == -9223372036854775803L) {
                int i11 = this.O;
                int i12 = mk7.A5;
                this.O = i11 & (-33);
            } else if (rj5Var.getUid() == -9223372036854775802L) {
                int i13 = this.O;
                int i14 = mk7.A5;
                this.O = i13 & (-65);
            } else if (rj5Var.getUid() == -9223372036854775801L) {
                int i15 = this.O;
                int i16 = mk7.A5;
                this.O = i15 & (-129);
            }
            l0();
            i0();
            return;
        }
        rj5 rj5Var2 = this.U;
        if (rj5Var2 != null) {
            rj5Var2.a();
        }
        this.U = rj5Var;
        rj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.N);
        ex7.f(this.currentAccount).b(this, 2);
        ex7.f(this.currentAccount).b(this, ex7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.N);
        ex7.f(this.currentAccount).n(this, 2);
        ex7.f(this.currentAccount).n(this, ex7.T);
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
                ane.l(l7Var, 34, yle.Gi, null);
                ane.v(this.c, yle.Hi, null);
            }
            ch9 ch9Var = this.d;
            if (ch9Var != null) {
                ch9Var.F1();
            }
            he heVar = this.a;
            if (heVar != null) {
                nm.z3(heVar, yle.v0(null, yle.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof rj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        hbf hbfVar = this.b;
        if (hbfVar != null) {
            hbfVar.requestLayout();
        }
    }
}
