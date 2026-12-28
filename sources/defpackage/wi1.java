package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wi1 extends jf9 {
    public final jj1 c;

    public wi1(jj1 jj1Var) {
        this.c = jj1Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.c.V;
    }

    @Override
    public final int d(int i) {
        jj1 jj1Var = this.c;
        if (i == jj1Var.W) {
            return 0;
        }
        if (i == jj1Var.a0) {
            return 2;
        }
        if (i == jj1Var.d0) {
            return 1;
        }
        if (i == jj1Var.X) {
            return 3;
        }
        if (i == jj1Var.f0) {
            return 4;
        }
        if (i != jj1Var.Y && i != jj1Var.g0 && i != jj1Var.j0 && i != jj1Var.l0 && i != jj1Var.n0) {
            if (i != jj1Var.b0 && i != jj1Var.i0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        jj1 jj1Var = this.c;
        long j = jj1Var.a;
        int i7 = kg9Var.f;
        View view = kg9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                jge jgeVar = (jge) view;
                                jgeVar.setFixedSize(0);
                                if (i == jj1Var.e0) {
                                    jgeVar.setFixedSize(12);
                                    jgeVar.setText("");
                                    return;
                                } else if (i == jj1Var.Z) {
                                    jgeVar.setText(ki6.M0(2131752235, null));
                                    return;
                                } else if (i == jj1Var.c0) {
                                    jgeVar.setText(ki6.M0(jj1Var.Z0(), null));
                                    return;
                                } else if (i == jj1Var.h0) {
                                    jgeVar.setText(ki6.M0(jj1Var.W0(), null));
                                    return;
                                } else if (i == jj1Var.k0) {
                                    jgeVar.setText(ki6.M0(jj1Var.Q0(), null));
                                    return;
                                } else if (i == jj1Var.m0) {
                                    jgeVar.setText(ki6.M0(jj1Var.M0(), null));
                                    return;
                                } else if (i == jj1Var.o0) {
                                    jgeVar.setText(ki6.M0(jj1Var.X0(), null));
                                    return;
                                } else if (i == 0) {
                                    jgeVar.setText("");
                                    jgeVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        xi1 xi1Var = (xi1) view;
                        xi1Var.e = false;
                        hua huaVar = xi1Var.a;
                        xi1Var.setWillNotDraw(true);
                        if (i == jj1Var.Y) {
                            i6 = ((e) jj1Var).currentAccount;
                            xi1Var.a(i6, jj1Var.f, true);
                            huaVar.l(ki6.M0(2131752234, null), false);
                            if (jj1Var.b < jj1Var.getMessagesController().r4.l2.f()) {
                                xi1Var.e(jj1Var.getMessagesController().r4.l2.f());
                            } else {
                                xi1Var.e(0);
                            }
                            xi1Var.c(jj1Var.n, false, false);
                            return;
                        } else if (i == jj1Var.g0) {
                            i5 = ((e) jj1Var).currentAccount;
                            xi1Var.a(i5, jj1Var.s, false);
                            huaVar.l(ki6.M0(2131752248, null), false);
                            if (jj1Var.i0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            xi1Var.e = z;
                            xi1Var.setWillNotDraw(!z);
                            if (jj1Var.b < jj1Var.V0()) {
                                xi1Var.e(jj1Var.V0());
                            } else {
                                xi1Var.e(0);
                            }
                            xi1Var.c(jj1Var.x, false, false);
                            return;
                        } else if (i == jj1Var.j0) {
                            i4 = ((e) jj1Var).currentAccount;
                            xi1Var.a(i4, jj1Var.s, false);
                            huaVar.l(ki6.M0(jj1Var.S0(), null), false);
                            if (jj1Var.b < jj1Var.R0()) {
                                xi1Var.e(jj1Var.R0());
                            } else {
                                xi1Var.e(0);
                            }
                            xi1Var.c(fj3.f(jj1Var.H), fj3.A(jj1Var.H), false);
                            return;
                        } else if (i == jj1Var.l0) {
                            i3 = ((e) jj1Var).currentAccount;
                            xi1Var.a(i3, jj1Var.s, false);
                            huaVar.l(ki6.M0(jj1Var.N0(), null), false);
                            if (jj1Var.b < jj1Var.T0()) {
                                xi1Var.e(jj1Var.T0());
                            } else {
                                xi1Var.e(0);
                            }
                            vub P0 = jj1Var.getMessagesController().P0(-j);
                            if (P0 != null && (stickerSet2 = P0.emojiset) != null) {
                                xi1Var.c(jj1Var.P0(stickerSet2), false, false);
                                return;
                            } else {
                                xi1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == jj1Var.n0) {
                            huaVar.l(ki6.M0(jj1Var.Y0(), null), false);
                            xi1Var.e(0);
                            vub P02 = jj1Var.getMessagesController().P0(-j);
                            if (P02 != null && (stickerSet = P02.stickerset) != null) {
                                xi1Var.d(jj1Var.O0(stickerSet));
                                return;
                            } else {
                                xi1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    tfe tfeVar = (tfe) view;
                    if (i == jj1Var.i0) {
                        tfeVar.k(ki6.M0(2131752253, null), false);
                        return;
                    }
                    tfeVar.k(ki6.M0(jj1Var.b1(), null), false);
                    if (jj1Var.b < jj1Var.L0()) {
                        tfeVar.j(jj1Var.L0());
                        return;
                    } else {
                        tfeVar.j(0);
                        return;
                    }
                }
                ((pc8) view).a(jj1Var.s, false);
                return;
            }
            ((aj1) view).a(jj1Var.f, false);
            return;
        }
        cj1 cj1Var = (cj1) view;
        xb8 xb8Var = cj1Var.a;
        bj1 bj1Var = cj1Var.b;
        i2 = ((e) jj1Var).currentAccount;
        xb8Var.b(i2, jj1Var.s, false);
        bj1Var.b(jj1Var.s, false);
        bj1Var.d(jj1Var.x, false, false);
        bj1Var.setForum(jj1Var.d1());
        bj1Var.e(fj3.f(jj1Var.H), false, false);
        bj1Var.a(jj1Var.f);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        wie wieVar;
        wie wieVar2;
        wie wieVar3;
        int i2;
        wie wieVar4;
        int i3;
        wie wieVar5;
        hj1 hj1Var;
        wie wieVar6;
        int i4;
        wie wieVar7;
        jr5 jr5Var;
        wie wieVar8;
        int i5;
        jj1 jj1Var = this.c;
        if (i == 0) {
            Activity parentActivity = jj1Var.getParentActivity();
            jr5Var = ((e) jj1Var).parentLayout;
            int U0 = jj1Var.U0();
            long j = jj1Var.a;
            wieVar8 = ((e) jj1Var).resourceProvider;
            ule uleVar = new ule(parentActivity, jr5Var, U0, j, wieVar8);
            uleVar.L = true;
            uleVar.setImportantForAccessibility(4);
            uleVar.y = jj1Var;
            Drawable drawable = jj1Var.L;
            i5 = ((e) jj1Var).currentAccount;
            Drawable e = av8.e(drawable, i5, jj1Var.J, jj1Var.N);
            jj1Var.L = e;
            uleVar.setOverrideBackground(e);
            hj1Var = uleVar;
        } else if (i == 2) {
            Activity parentActivity2 = jj1Var.getParentActivity();
            i4 = ((e) jj1Var).currentAccount;
            wieVar7 = ((e) jj1Var).resourceProvider;
            hj1 hj1Var2 = new hj1(i4, wieVar7, parentActivity2);
            hj1Var2.setWithRemovedStub(true);
            String h = sg2.h(jj1Var.J);
            if (h == null && jj1Var.J == null && jj1Var.K != null) {
                h = "❌";
            }
            hj1Var2.a(h, false);
            hj1Var2.setGalleryWallpaper(jj1Var.K);
            hj1Var2.setOnEmoticonSelected(new d8f(this) {
                public final wi1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    wi1 wi1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            jj1 jj1Var2 = wi1Var.c;
                            if (str == null) {
                                jj1Var2.J = jj1Var2.K;
                            } else if (str.equals("❌")) {
                                jj1Var2.J = null;
                            } else {
                                ?? tLObject = new TLObject();
                                jj1Var2.J = tLObject;
                                tLObject.id = 0L;
                                tLObject.flags |= 4;
                                tLObject.settings = new TLObject();
                                jj1Var2.J.settings.emoticon = str;
                            }
                            jj1Var2.m1(true);
                            jj1Var2.p1(true);
                            return;
                        default:
                            jj1 jj1Var3 = wi1Var.c;
                            jj1Var3.s = ((Integer) obj).intValue();
                            if (jj1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                jj1Var3.H = null;
                            }
                            jj1Var3.m1(true);
                            jj1Var3.q1();
                            jj1Var3.o1(true);
                            return;
                    }
                }
            });
            hj1Var = hj1Var2;
        } else if (i == 5) {
            hj1Var = new tfe(jj1Var.getParentActivity(), jj1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = jj1Var.getParentActivity();
            wieVar6 = ((e) jj1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = wieVar6;
            hua huaVar = new hua(parentActivity3);
            frameLayout.a = huaVar;
            huaVar.setTextSize(16);
            cke.W(huaVar, aje.A6, wieVar6);
            frameLayout.addView(huaVar, nqh.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new an(nm.M(24.0f), 13, frameLayout, false);
            hj1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = jj1Var.getParentActivity();
            i3 = ((e) jj1Var).currentAccount;
            wieVar5 = ((e) jj1Var).resourceProvider;
            aj1 aj1Var = new aj1(i3, wieVar5, parentActivity4);
            aj1Var.b.setOnItemClickListener(new k0(this, aj1Var, (byte) 6));
            hj1Var = aj1Var;
        } else if (i == 4) {
            Activity parentActivity5 = jj1Var.getParentActivity();
            i2 = ((e) jj1Var).currentAccount;
            wieVar4 = ((e) jj1Var).resourceProvider;
            pc8 pc8Var = new pc8(0, i2, wieVar4, parentActivity5);
            pc8Var.setDivider(false);
            pc8Var.setOnColorClick(new d8f(this) {
                public final wi1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    wi1 wi1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            jj1 jj1Var2 = wi1Var.c;
                            if (str == null) {
                                jj1Var2.J = jj1Var2.K;
                            } else if (str.equals("❌")) {
                                jj1Var2.J = null;
                            } else {
                                ?? tLObject = new TLObject();
                                jj1Var2.J = tLObject;
                                tLObject.id = 0L;
                                tLObject.flags |= 4;
                                tLObject.settings = new TLObject();
                                jj1Var2.J.settings.emoticon = str;
                            }
                            jj1Var2.m1(true);
                            jj1Var2.p1(true);
                            return;
                        default:
                            jj1 jj1Var3 = wi1Var.c;
                            jj1Var3.s = ((Integer) obj).intValue();
                            if (jj1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                jj1Var3.H = null;
                            }
                            jj1Var3.m1(true);
                            jj1Var3.q1();
                            jj1Var3.o1(true);
                            return;
                    }
                }
            });
            hj1Var = pc8Var;
        } else if (i == 1) {
            FrameLayout cj1Var = new cj1(jj1Var, jj1Var.getParentActivity());
            hj1Var = cj1Var;
            if (jj1Var.d) {
                cj1Var.setTag(-33024);
                hj1Var = cj1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = jj1Var.getParentActivity();
            wieVar3 = ((e) jj1Var).resourceProvider;
            hj1Var = new zl5(parentActivity6, wieVar3);
        } else if (i == 9) {
            Activity parentActivity7 = jj1Var.getParentActivity();
            wieVar2 = ((e) jj1Var).resourceProvider;
            hj1Var = new zb8(wieVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = jj1Var.getParentActivity();
            wieVar = ((e) jj1Var).resourceProvider;
            kp4 kp4Var = new kp4(parentActivity8, wieVar);
            kp4Var.setIsSingleCell(true);
            kp4Var.setViewType(35);
            hj1Var = kp4Var;
        } else {
            hj1Var = new jge(jj1Var.getParentActivity());
        }
        return new kg9(hj1Var);
    }

    @Override
    public final void y(kg9 kg9Var) {
        View view = kg9Var.a;
        boolean z = view instanceof cj1;
        jj1 jj1Var = this.c;
        if (z) {
            bj1 bj1Var = ((cj1) view).b;
            TLRPC.EmojiStatus emojiStatus = jj1Var.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                bj1Var.c(xi7.a(emojiStatus), false);
                bj1Var.d(((TLRPC.TL_emojiStatusCollectible) jj1Var.H).pattern_document_id, true, false);
            } else {
                bj1Var.b(jj1Var.s, false);
                bj1Var.d(jj1Var.x, false, false);
            }
            bj1Var.e(fj3.f(jj1Var.H), fj3.A(jj1Var.H), false);
            bj1Var.setForum(jj1Var.d1());
            bj1Var.a(jj1Var.f);
        } else if (view instanceof ule) {
            ((ule) view).setOverrideBackground(jj1Var.L);
        } else {
            jj1.n1(view);
        }
    }
}
