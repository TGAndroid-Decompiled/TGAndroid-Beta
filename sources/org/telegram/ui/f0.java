package org.telegram.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class f0 extends ai9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.O0;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ThemeActivity themeActivity = this.e;
        if (i != themeActivity.b0 && i != themeActivity.L && i != themeActivity.c0 && i != themeActivity.Z && i != themeActivity.Q && i != themeActivity.R && i != themeActivity.N && i != themeActivity.M) {
            if (i != themeActivity.g0 && i != themeActivity.a0 && i != themeActivity.z0 && i != themeActivity.F0 && i != themeActivity.L0) {
                if (i != themeActivity.w0 && i != themeActivity.W && i != themeActivity.d0 && i != themeActivity.P && i != themeActivity.i0 && i != themeActivity.s0 && i != themeActivity.p0 && i != themeActivity.K && i != themeActivity.N0 && i != themeActivity.D0 && i != themeActivity.G0 && i != themeActivity.H0 && i != themeActivity.I0) {
                    if (i != themeActivity.S && i != themeActivity.T && i != themeActivity.U && i != themeActivity.V) {
                        if (i != themeActivity.X && i != themeActivity.e0 && i != themeActivity.h0 && i != themeActivity.y && i != themeActivity.n0 && i != themeActivity.x && i != themeActivity.q0 && i != themeActivity.o0 && i != themeActivity.x0 && i != themeActivity.A0 && i != themeActivity.M0 && i != themeActivity.J0 && i != themeActivity.K0 && i != themeActivity.j0) {
                            if (i == themeActivity.f0) {
                                return 6;
                            }
                            if (i != themeActivity.Y && i != themeActivity.H && i != themeActivity.F) {
                                i2 = themeActivity.raiseToListenRow;
                                if (i != i2) {
                                    i3 = themeActivity.pauseOnRecordRow;
                                    if (i != i3 && i != themeActivity.E) {
                                        i4 = themeActivity.pauseOnMediaRow;
                                        if (i != i4 && i != themeActivity.G) {
                                            i5 = themeActivity.sensitiveContentRow;
                                            if (i != i5) {
                                                i6 = themeActivity.textSizeRow;
                                                if (i == i6) {
                                                    return 8;
                                                }
                                                if (i != themeActivity.r0) {
                                                    i7 = themeActivity.nightThemeRow;
                                                    if (i != i7) {
                                                        i8 = themeActivity.browserRow;
                                                        if (i != i8) {
                                                            if (i == themeActivity.t0) {
                                                                return 11;
                                                            }
                                                            if (i != themeActivity.v0) {
                                                                i9 = themeActivity.bubbleRadiusRow;
                                                                if (i != i9) {
                                                                    i10 = themeActivity.backgroundRow;
                                                                    if (i != i10 && i != themeActivity.C0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.E0) {
                                                                                    if (i == themeActivity.y0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.B0) {
                                                                                        return 16;
                                                                                    }
                                                                                    if (i == themeActivity.u0) {
                                                                                        return 17;
                                                                                    }
                                                                                    if (i != themeActivity.I && i != themeActivity.J) {
                                                                                        i14 = themeActivity.appIconSelectorRow;
                                                                                        if (i != i14) {
                                                                                            i15 = themeActivity.changeUserColor;
                                                                                            if (i == i15) {
                                                                                                return 21;
                                                                                            }
                                                                                            if (i == themeActivity.k0) {
                                                                                                return 22;
                                                                                            }
                                                                                            if (i == themeActivity.l0) {
                                                                                                return 23;
                                                                                            }
                                                                                            return 1;
                                                                                        }
                                                                                        return 20;
                                                                                    }
                                                                                    return 19;
                                                                                }
                                                                                return 14;
                                                                            }
                                                                            return 14;
                                                                        }
                                                                        return 14;
                                                                    }
                                                                    return 14;
                                                                }
                                                                return 13;
                                                            }
                                                            return 12;
                                                        }
                                                        return 10;
                                                    }
                                                    return 10;
                                                }
                                                return 9;
                                            }
                                            return 7;
                                        }
                                        return 7;
                                    }
                                    return 7;
                                }
                                return 7;
                            }
                            return 7;
                        }
                        return 5;
                    }
                    return 4;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        String M0;
        String M02;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String M03;
        String M04;
        int i16 = cj9Var.f;
        View view = cj9Var.a;
        ThemeActivity themeActivity = this.e;
        boolean z2 = false;
        boolean z3 = true;
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 4) {
                    if (i16 != 5) {
                        if (i16 != 6) {
                            if (i16 != 7) {
                                if (i16 != 14) {
                                    if (i16 != 17) {
                                        if (i16 != 19) {
                                            if (i16 != 21) {
                                                if (i16 != 23) {
                                                    switch (i16) {
                                                        case 10:
                                                            iy7 iy7Var = (iy7) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    iy7Var.b(wi6.M0(2131748881, null), wi6.M0(2131748880, null), 2131232043, themeActivity.getMessagesController().T2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (p0c.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = p0c.A0();
                                                            } else {
                                                                M03 = wi6.M0(2131753769, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = p0c.o;
                                                                if (i17 == 1) {
                                                                    M04 = wi6.M0(2131753773, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = wi6.M0(2131753772, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = wi6.M0(2131753782, "AutoNightAdaptive");
                                                                }
                                                                M03 = ho4.x(M04, " ", M03);
                                                            }
                                                            iy7Var.b(wi6.M0(2131753770, "AutoNightTheme"), M03, 2131231855, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.I1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            bi9 bi9Var = (bi9) view;
                                                            g0 g0Var = (g0) bi9Var.getAdapter();
                                                            g0Var.f();
                                                            int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = g0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((cc6) bi9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                g1c g1cVar = (g1c) view;
                                                int i18 = themeActivity.m0;
                                                if (i18 == 1) {
                                                    i13 = 2131748134;
                                                } else if (i18 == 2) {
                                                    i13 = 2131748136;
                                                } else {
                                                    i13 = 2131748138;
                                                }
                                                g1cVar.d(wi6.M0(i13, null), false);
                                                return;
                                            }
                                            ((sd8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        id9 id9Var = (id9) view;
                                        if (i == themeActivity.I) {
                                            id9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            id9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((sf3) view).a();
                                    return;
                                }
                                gxb gxbVar = (gxb) view;
                                gxbVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    gxbVar.setSubtitle(null);
                                    int i19 = p0c.k6;
                                    gxbVar.g(i19, i19);
                                    String M05 = wi6.M0(2131752525, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    gxbVar.o(2131232080, M05, z2);
                                    return;
                                } else if (i != themeActivity.C0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                gxbVar.g(p0c.D5, p0c.A6);
                                                gxbVar.o(2131232052, wi6.M0(2131744338, null), true);
                                                gxbVar.setSubtitle(wi6.M0(2131744337, null));
                                                gxbVar.s = 64;
                                                gxbVar.x = (byte) 60;
                                                gxbVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.E0) {
                                                gxbVar.g(p0c.D5, p0c.A6);
                                                gxbVar.o(2131232051, wi6.M0(2131744785, null), false);
                                                gxbVar.setSubtitle(wi6.M0(2131744811, null));
                                                gxbVar.s = 64;
                                                gxbVar.x = (byte) 60;
                                                gxbVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        gxbVar.g(p0c.D5, p0c.A6);
                                        gxbVar.o(2131232028, wi6.M0(2131748535, null), true);
                                        gxbVar.setSubtitle(wi6.M0(2131748534, null));
                                        gxbVar.x = (byte) 60;
                                        gxbVar.s = 64;
                                        gxbVar.y = 20;
                                        return;
                                    }
                                    gxbVar.setSubtitle(null);
                                    int i20 = p0c.k6;
                                    gxbVar.g(i20, i20);
                                    gxbVar.o(2131232111, wi6.M0(2131751668, null), false);
                                    return;
                                } else {
                                    gxbVar.setSubtitle(null);
                                    int i21 = p0c.k6;
                                    gxbVar.g(i21, i21);
                                    gxbVar.o(2131232414, wi6.M0(2131751237, null), true);
                                    return;
                                }
                            }
                            kxb kxbVar = (kxb) view;
                            if (i == themeActivity.Y) {
                                kxbVar.f(wi6.M0(2131753777, "AutoNightLocation"), p0c.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                kxbVar.f(wi6.M0(2131751113, "EnableAnimations"), pk7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                kxbVar.f(wi6.M0(2131745216, "SendByEnter"), pk7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    kxbVar.g(wi6.M0(2131746019, "RaiseToListen"), wi6.M0(2131746018, "RaiseToListenInfo"), hqa.n0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            kxbVar.f(wi6.M0(2131747025, null), hqa.A0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                kxbVar.g(wi6.M0(2131744914, null), wi6.M0(2131744913, null), themeActivity.getMessagesController().j5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            kxbVar.g(wi6.M0(2131751394, "DirectShare"), wi6.M0(2131751393, "DirectShareInfo"), hqa.s0, false, true);
                                            return;
                                        }
                                    }
                                    kxbVar.g(wi6.M0(2131747024, null), wi6.M0(2131747023, "PauseMusicOnRecordInfo"), hqa.z0, true, true);
                                    return;
                                } else {
                                    kxbVar.g(wi6.M0(2131747846, "NextMediaTap"), wi6.M0(2131747845, "NextMediaTapInfo"), hqa.o0, true, true);
                                    return;
                                }
                            } else {
                                kxbVar.g(wi6.M0(2131746017, "RaiseToSpeak"), wi6.M0(2131746016, "RaiseToSpeakInfo"), hqa.m0, true, true);
                                return;
                            }
                        }
                        ((i01) view).setProgress(p0c.q);
                        return;
                    }
                    jm5 jm5Var = (jm5) view;
                    if (i == themeActivity.X) {
                        jm5Var.setText(wi6.M0(2131753774, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        jm5Var.setText(wi6.M0(2131753781, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        jm5Var.setText(wi6.M0(2131753775, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        jm5Var.setText(wi6.M0(2131745573, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.n0) {
                        if (themeActivity.f == 3) {
                            jm5Var.setText(wi6.M0(2131752814, "BuildMyOwnTheme"));
                            return;
                        } else {
                            jm5Var.setText(wi6.M0(2131751967, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        jm5Var.setText(wi6.M0(2131743668, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.q0) {
                        jm5Var.setText(wi6.M0(2131752181, "ChatList"));
                        return;
                    } else if (i == themeActivity.o0) {
                        jm5Var.setText(wi6.M0(2131752815, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.x0) {
                        jm5Var.setText(wi6.M0(2131752178, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.A0) {
                        jm5Var.setText(wi6.M0(2131745235, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.M0) {
                        jm5Var.setText(wi6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.K0) {
                        jm5Var.setText(wi6.M0(2131747358, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.J0) {
                        jm5Var.setText(wi6.M0(2131748329, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.j0) {
                        jm5Var.setText(wi6.M0(2131748140, null));
                        return;
                    } else {
                        return;
                    }
                }
                w3c w3cVar = (w3c) view;
                if (i == themeActivity.S) {
                    String M06 = wi6.M0(2131753779, "AutoNightDisabled");
                    if (p0c.o == 0) {
                        z2 = true;
                    }
                    w3cVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = wi6.M0(2131753773, "AutoNightScheduled");
                    if (p0c.o == 1) {
                        z2 = true;
                    }
                    w3cVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = wi6.M0(2131753782, "AutoNightAdaptive");
                    if (p0c.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    w3cVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = wi6.M0(2131753772, "AutoNightSystemDefault");
                    if (p0c.o != 3) {
                        z3 = false;
                    }
                    w3cVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            wxb wxbVar = (wxb) view;
            wxbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                wxbVar.setText(wi6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (p0c.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                wxbVar.setText(ThemeActivity.y0());
                return;
            } else if (i == themeActivity.z0) {
                wxbVar.setText(wi6.M0(2131752177, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.L0) {
                wxbVar.setText(wi6.M0(2131748534, "LiteModeInfo"));
                return;
            } else {
                wxbVar.setFixedSize(12);
                wxbVar.setText("");
                return;
            }
        }
        fzb fzbVar = (fzb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (p0c.o != 0 && p0c.J != null) {
                fzbVar.c(wi6.M0(2131753770, null), p0c.A0(), false, false);
            } else {
                fzbVar.c(wi6.M0(2131753770, null), wi6.M0(2131753769, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i22 = p0c.r;
            int i23 = i22 / 60;
            fzbVar.c(wi6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i24 = p0c.s;
            int i25 = i24 / 60;
            fzbVar.c(wi6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i25), Integer.valueOf(i24 - (i25 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            fzbVar.c(wi6.M0(2131753767, "AutoNightUpdateLocation"), p0c.w, false, false);
        } else if (i == themeActivity.R) {
            int i26 = pk7.e1().getInt("sortContactsBy", 0);
            if (i26 == 0) {
                M02 = wi6.M0(2131751556, "Default");
            } else if (i26 == 1) {
                M02 = wi6.M0(2131744842, "FirstName");
            } else {
                M02 = wi6.M0(2131744841, "LastName");
            }
            fzbVar.c(wi6.M0(2131744846, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            fzbVar.b(wi6.M0(2131748936, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i27 = hqa.p1;
            if (i27 == 0) {
                M0 = wi6.M0(2131751322, "DistanceUnitsAutomatic");
            } else if (i27 == 1) {
                M0 = wi6.M0(2131751321, "DistanceUnitsKilometers");
            } else {
                M0 = wi6.M0(2131751320, "DistanceUnitsMiles");
            }
            String M010 = wi6.M0(2131751323, "DistanceUnits");
            boolean z4 = themeActivity.T0;
            if (themeActivity.I0 < 0) {
                z3 = false;
            }
            fzbVar.c(M010, M0, z4, z3);
            themeActivity.T0 = false;
        } else if (i == themeActivity.M) {
            fzbVar.c(wi6.M0(2131745389, null), x6a.a().a, themeActivity.U0, false);
        } else if (i == themeActivity.N) {
            String M011 = wi6.M0(2131748101, null);
            if (hqa.p0) {
                i3 = 2131748099;
            } else {
                i3 = 2131748100;
            }
            fzbVar.c(M011, wi6.M0(i3, null), themeActivity.S0, false);
            themeActivity.S0 = false;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        re7 re7Var;
        int i6;
        tr5 tr5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                re7Var = new fzb(context);
                break;
            case 2:
                re7Var = new wxb(context);
                break;
            case 3:
                re7Var = new aoa(context, (nu9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                r1c.X(textView, p0c.A6, null);
                vu8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (wi6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = wi6.a0;
                if (z3) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                int i10 = i3 | 48;
                if (z3) {
                    f = 71.0f;
                } else {
                    f = 21.0f;
                }
                if (!z3) {
                    f2 = 23.0f;
                }
                frameLayout.addView(textView, n6f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                r1c.s(imageView, p0c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232793);
                if (!wi6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, n6f.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                re7Var = frameLayout;
                break;
            case 5:
                re7Var = new jm5(context);
                break;
            case 6:
                re7Var = new c1c(this, context);
                break;
            case 7:
                re7Var = new kxb(context);
                break;
            case 8:
                re7Var = new k1c(themeActivity, context);
                break;
            case 9:
                frameLayout = new d1c(context, (byte) 0);
                frameLayout.b = new qc2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    qc2[] qc2VarArr = (qc2[]) frameLayout.b;
                    if (i11 >= qc2VarArr.length) {
                        re7Var = frameLayout;
                        break;
                    } else {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qc2 qc2Var = new qc2(context, (byte) 0);
                        qc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        qc2Var.e = textPaint;
                        qc2Var.setWillNotDraw(false);
                        qc2Var.c = z;
                        if (z) {
                            i4 = 2131752179;
                        } else {
                            i4 = 2131752180;
                        }
                        qc2Var.setContentDescription(wi6.M0(i4, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        pc2 pc2Var = new pc2(qc2Var, context);
                        qc2Var.d = pc2Var;
                        pc2Var.setSize(bm.M(20.0f));
                        qc2Var.addView(pc2Var, n6f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = hqa.m1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        pc2Var.a(z2, false);
                        qc2VarArr[i11] = qc2Var;
                        qc2 qc2Var2 = ((qc2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(qc2Var2, n6f.m(0.5f, -1, -1, i5, 0, 0));
                        ((qc2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    }
                }
            case 10:
                re7Var = new iy7(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                e1c e1cVar = new e1c(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = e1cVar;
                e1cVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new oi9(-1, bm.M(148.0f)));
                re7Var = view;
                break;
            case 12:
                final f1c f1cVar = new f1c(context, null, (byte) 0);
                f1cVar.setFocusable(false);
                f1cVar.setItemAnimator(null);
                f1cVar.setLayoutAnimation(null);
                f1cVar.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                f1cVar.setClipToPadding(false);
                cc6 cc6Var = new cc6();
                cc6Var.i1(0);
                f1cVar.setLayoutManager(cc6Var);
                final g0 g0Var = new g0(themeActivity, context);
                f1cVar.setAdapter(g0Var);
                f1cVar.setOnItemClickListener(new ph9() {
                    @Override
                    public final void e(int i12, View view2) {
                        o0c B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = p0c.J;
                        } else {
                            B0 = p0c.B0();
                        }
                        o0c o0cVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new k3c(o0cVar, false, 1, false, z8));
                        } else {
                            n0c n0cVar = (n0c) g0Var2.e.get(i12);
                            int i13 = o0cVar.Z;
                            int i14 = n0cVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                p0c.J1(o0cVar, z7, i14, view2);
                                e24.q(o0cVar, n0cVar.a);
                                p0c.L1(themeActivity2);
                            } else {
                                if (i14 >= 100) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (b == 1) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                themeActivity2.presentFragment(new k3c(o0cVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = bm.M(52.0f);
                        int i15 = left - M;
                        f1c f1cVar2 = f1cVar;
                        if (i15 < 0) {
                            f1cVar2.C0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > f1cVar2.getMeasuredWidth()) {
                                f1cVar2.C0(i16 - f1cVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = f1cVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = f1cVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                f1cVar.setOnItemLongClickListener((rh9) new n2a(this, g0Var, (byte) 14));
                f1cVar.setLayoutParams(new oi9(-1, bm.M(62.0f)));
                re7Var = f1cVar;
                break;
            case 13:
                frameLayout = new a1c(themeActivity, context);
                re7Var = frameLayout;
                break;
            case 14:
            case 18:
            default:
                re7Var = new gxb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new ysb(context, i6);
                re7Var = frameLayout;
                break;
            case 16:
                tr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                frameLayout = new ce8(context, tr5Var, 0);
                frameLayout.setImportantForAccessibility(4);
                re7Var = frameLayout;
                break;
            case 17:
                frameLayout = new sf3(context, themeActivity, themeActivity.f);
                frameLayout.setFocusable(false);
                frameLayout.setLayoutParams(new oi9(-1, -2));
                re7Var = frameLayout;
                break;
            case 19:
                re7Var = new id9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new bi9(context, null);
                frameLayout.f3 = new ArrayList();
                frameLayout.h3 = i7;
                frameLayout.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                frameLayout.setFocusable(false);
                frameLayout.setItemAnimator(null);
                frameLayout.setLayoutAnimation(null);
                cc6 cc6Var2 = new cc6(0, false);
                frameLayout.g3 = cc6Var2;
                frameLayout.setLayoutManager(cc6Var2);
                frameLayout.setAdapter(new js(frameLayout, (byte) 0));
                frameLayout.i(new ks(frameLayout, (byte) 0));
                frameLayout.setOnItemClickListener(new is((Object) frameLayout, themeActivity, context, (byte) 0));
                frameLayout.H1();
                re7Var = frameLayout;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                re7Var = new sd8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                re7 re7Var2 = new re7(context);
                re7Var2.setDelegate(new n2a(this, re7Var2, (byte) 13));
                re7Var = re7Var2;
                break;
            case 23:
                ?? wxbVar = new wxb(context);
                wxbVar.E = -1;
                wxbVar.F = 1.0f;
                re7Var = wxbVar;
                break;
        }
        return new cj9(re7Var);
    }

    @Override
    public final void y(cj9 cj9Var) {
        boolean z;
        if (cj9Var.f == 4) {
            w3c w3cVar = (w3c) cj9Var.a;
            if (cj9Var.b() == p0c.o) {
                z = true;
            } else {
                z = false;
            }
            w3cVar.setTypeChecked(z);
        }
    }
}
