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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements ss7, View.OnClickListener {
    public int H;
    public rm I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public bm6 S;
    public ArrayList T;
    public sg5 U;
    public int V;
    public int W;
    public je a;
    public kjf b;
    public n7 c;
    public rb9 d;
    public zm4 e;
    public jg5 f;
    public jjf h;
    public hjf n;
    public ds4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new bm6();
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
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.Ki));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.h6));
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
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
            frameLayout.b = pm.M(8.0f);
            xo xoVar = new xo(parentActivity, true, true, true);
            frameLayout.c = xoVar;
            int i4 = ave.u8;
            bwe.U(xoVar, i4, null);
            xoVar.setTextSize(pm.M(18.0f));
            xoVar.setGravity(3);
            xoVar.setTypeface(pm.o());
            xoVar.setPadding(0, pm.M(6.0f), 0, pm.M(12.0f));
            frameLayout.addView(xoVar);
            xo xoVar2 = new xo(parentActivity, true, true, true);
            frameLayout.d = xoVar2;
            xoVar2.setTag(Integer.valueOf(ave.v8));
            bwe.U(xoVar2, i4, null);
            xoVar2.setTextSize(pm.M(14.0f));
            xoVar2.setGravity(3);
            xoVar2.setPadding(0, 0, pm.M(10.0f), 0);
            frameLayout.addView(xoVar2);
            xoVar.getDrawable().K = true;
            xoVar2.getDrawable().K = true;
            t43 t43Var = t43.f;
            xoVar.b(1.0f, 150L, t43Var);
            xoVar2.b(1.0f, 150L, t43Var);
            frameLayout.setClipChildren(false);
            this.I = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = rf6.a0;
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
            aVar.addView((View) frameLayout, g2i.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.N;
        if (b != 0 && b != 2) {
            if (b == 1) {
                k0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(rf6.M0(2131750728, null));
            } else {
                aVar2.setTitle(rf6.M0(2131750652, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new u4f(this, (byte) 8));
        v8 v8Var = new v8(this, context, (byte) 1);
        this.fragmentView = v8Var;
        je jeVar = new je(this, context, (byte) 6);
        this.a = jeVar;
        jeVar.setVerticalScrollBarEnabled(false);
        pm.z3(this.a, ave.v0(null, ave.X5, false));
        v8Var.addView(this.a);
        kjf kjfVar = new kjf(this, context);
        this.b = kjfVar;
        this.a.addView(kjfVar, g2i.c(-2.0f, -1));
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
                        pm.J3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.j0();
                        return;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        bwe.A(this.c, ave.Gi, null);
        bwe.X(this.c, ave.A6, null);
        bwe.v(this.c, ave.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | 176);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        n7 n7Var3 = this.c;
        int i5 = 5;
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(rf6.M0(2131745297, null));
        this.c.setCustomSelectionActionModeCallback(new s48((byte) 4));
        this.c.setOnKeyListener(new fg5(this, (byte) 1));
        this.c.addTextChangedListener(new yhb(this, (byte) 7));
        zm4 zm4Var = new zm4(context, null);
        this.e = zm4Var;
        zm4Var.setViewType(10);
        zm4 zm4Var2 = this.e;
        zm4Var2.x = false;
        zm4Var2.setItemsCount(3);
        zm4 zm4Var3 = this.e;
        int i6 = ave.A8;
        int i7 = ave.c6;
        zm4Var3.e(i6, i7, i7);
        v8Var.addView(this.e);
        jg5 jg5Var = new jg5(context, this.e, 1, null, (byte) 2);
        this.f = jg5Var;
        jg5Var.e(uv2.r(this.currentAccount).y(), true);
        this.f.d.setText(rf6.M0(2131747759, null));
        v8Var.addView(this.f);
        l86 l86Var = new l86(1, false);
        rb9 rb9Var = new rb9(context, null);
        this.d = rb9Var;
        rb9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        rb9 rb9Var2 = this.d;
        jjf jjfVar = new jjf(this, context);
        this.h = jjfVar;
        rb9Var2.setAdapter(jjfVar);
        this.d.setLayoutManager(l86Var);
        this.d.setVerticalScrollBarEnabled(false);
        rb9 rb9Var3 = this.d;
        if (rf6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        rb9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new di3((byte) 17));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new pma(this, (byte) 21));
        this.s = ds4.b();
        ds4 ds4Var = new ds4(this.resourceProvider, context, false);
        this.r = ds4Var;
        ds4Var.setImageResource(2131231204);
        v8Var.addView(this.r, this.s);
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
                        pm.J3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.j0();
                        return;
                }
            }
        });
        this.r.setContentDescription(rf6.M0(2131747786, null));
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
                    int i9 = gg7.A5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = gg7.A5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = gg7.A5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = gg7.A5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = gg7.A5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = gg7.A5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = gg7.A5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = gg7.A5;
                str = "archived";
                i3 = 128;
            }
            if ((this.O & i3) != 0) {
                sg5 sg5Var = new sg5(this.c.getContext(), str);
                this.b.a(sg5Var, false);
                sg5Var.setOnClickListener(this);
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
                    sg5 sg5Var2 = new sg5(this.c.getContext(), O0);
                    this.b.a(sg5Var2, false);
                    sg5Var2.setOnClickListener(this);
                }
            }
        }
        k0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.N) {
            jg5 jg5Var = this.f;
            if (jg5Var != null) {
                jg5Var.e(false, true);
            }
            jjf jjfVar = this.h;
            if (jjfVar != null) {
                jjfVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = gg7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof tg5) {
                            ((tg5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ws7.T) {
            removeSelfFromStack();
        }
    }

    public final void f0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.f0():void");
    }

    public int getContainerHeight() {
        return this.H;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f7));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.g7));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.h7));
        arrayList.add(new dwe(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Gi));
        arrayList.add(new dwe(this.d, 4, new Class[]{tg5.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.Ji));
        arrayList.add(new dwe(this.d, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.c7));
        arrayList.add(new dwe(this.d, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.d7));
        arrayList.add(new dwe(this.d, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.e7));
        arrayList.add(new dwe(this.b, 0, new Class[]{sg5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Li));
        arrayList.add(new dwe(this.b, 0, new Class[]{sg5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Mi));
        return arrayList;
    }

    public final void i0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.i0(android.content.Context, android.view.View, int):void");
    }

    public final void j0() {
        bm6 bm6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bm6Var.m(); i++) {
            if (bm6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(bm6Var.j(i)));
            }
        }
        hjf hjfVar = this.n;
        if (hjfVar != null) {
            hjfVar.b(this.O, arrayList);
        }
        finishFragment();
    }

    public final void k0() {
        qs2 qs2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                qs2Var = getMessagesController().r4.u1;
            } else {
                qs2Var = getMessagesController().r4.t1;
            }
            int f = qs2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(rf6.a0("MembersCountZero", null, 2131748225, rf6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(rf6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            rm rmVar = this.I;
            if (i2 == 0) {
                rmVar.getTitle().c(rf6.M0(2131745191, null), true, true);
                int i3 = this.W;
                rm rmVar2 = this.I;
                if (i3 > 0) {
                    rmVar2.getSubtitleTextView().c(rf6.M0(2131745190, null), true, true);
                    return;
                } else {
                    rmVar2.getSubtitleTextView().c(rf6.M0(2131745188, null), true, true);
                    return;
                }
            }
            xo title = rmVar.getTitle();
            int i4 = this.x;
            title.setText(rf6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            rm rmVar3 = this.I;
            if (i5 > 0) {
                rmVar3.getSubtitleTextView().setText(rf6.M0(2131745189, null));
            } else {
                rmVar3.getSubtitleTextView().setText(rf6.M0(2131745187, null));
            }
        }
    }

    @Override
    public final void onClick(View view) {
        sg5 sg5Var = (sg5) view;
        if (sg5Var.H) {
            this.U = null;
            this.b.b(sg5Var);
            if (this.y == 2) {
                if (sg5Var.getUid() == -9223372036854775800L) {
                    this.O &= -2;
                } else if (sg5Var.getUid() == -9223372036854775799L) {
                    this.O &= -3;
                } else if (sg5Var.getUid() == Long.MIN_VALUE) {
                    this.O &= -5;
                } else if (sg5Var.getUid() == -9223372036854775807L) {
                    this.O &= -9;
                }
            } else if (sg5Var.getUid() == Long.MIN_VALUE) {
                int i = this.O;
                int i2 = gg7.A5;
                this.O = i & (-2);
            } else if (sg5Var.getUid() == -9223372036854775807L) {
                int i3 = this.O;
                int i4 = gg7.A5;
                this.O = i3 & (-3);
            } else if (sg5Var.getUid() == -9223372036854775806L) {
                int i5 = this.O;
                int i6 = gg7.A5;
                this.O = i5 & (-5);
            } else if (sg5Var.getUid() == -9223372036854775805L) {
                int i7 = this.O;
                int i8 = gg7.A5;
                this.O = i7 & (-9);
            } else if (sg5Var.getUid() == -9223372036854775804L) {
                int i9 = this.O;
                int i10 = gg7.A5;
                this.O = i9 & (-17);
            } else if (sg5Var.getUid() == -9223372036854775803L) {
                int i11 = this.O;
                int i12 = gg7.A5;
                this.O = i11 & (-33);
            } else if (sg5Var.getUid() == -9223372036854775802L) {
                int i13 = this.O;
                int i14 = gg7.A5;
                this.O = i13 & (-65);
            } else if (sg5Var.getUid() == -9223372036854775801L) {
                int i15 = this.O;
                int i16 = gg7.A5;
                this.O = i15 & (-129);
            }
            k0();
            f0();
            return;
        }
        sg5 sg5Var2 = this.U;
        if (sg5Var2 != null) {
            sg5Var2.a();
        }
        this.U = sg5Var;
        sg5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.N);
        ws7.f(this.currentAccount).b(this, 2);
        ws7.f(this.currentAccount).b(this, ws7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.N);
        ws7.f(this.currentAccount).n(this, 2);
        ws7.f(this.currentAccount).n(this, ws7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                bwe.l(n7Var, 34, ave.Gi, null);
                bwe.v(this.c, ave.Hi, null);
            }
            rb9 rb9Var = this.d;
            if (rb9Var != null) {
                rb9Var.F1();
            }
            je jeVar = this.a;
            if (jeVar != null) {
                pm.z3(jeVar, ave.v0(null, ave.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof sg5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        kjf kjfVar = this.b;
        if (kjfVar != null) {
            kjfVar.requestLayout();
        }
    }
}
