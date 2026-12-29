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
public final class c0 extends bh9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public c0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.R0;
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
        if (i != themeActivity.e0 && i != themeActivity.O && i != themeActivity.f0 && i != themeActivity.c0 && i != themeActivity.T && i != themeActivity.U && i != themeActivity.Q && i != themeActivity.P) {
            if (i != themeActivity.j0 && i != themeActivity.d0 && i != themeActivity.C0 && i != themeActivity.I0 && i != themeActivity.O0) {
                if (i != themeActivity.z0 && i != themeActivity.Z && i != themeActivity.g0 && i != themeActivity.S && i != themeActivity.l0 && i != themeActivity.v0 && i != themeActivity.s0 && i != themeActivity.N && i != themeActivity.Q0 && i != themeActivity.G0 && i != themeActivity.J0 && i != themeActivity.K0 && i != themeActivity.L0) {
                    if (i != themeActivity.V && i != themeActivity.W && i != themeActivity.X && i != themeActivity.Y) {
                        if (i != themeActivity.a0 && i != themeActivity.h0 && i != themeActivity.k0 && i != themeActivity.y && i != themeActivity.q0 && i != themeActivity.x && i != themeActivity.t0 && i != themeActivity.r0 && i != themeActivity.A0 && i != themeActivity.D0 && i != themeActivity.P0 && i != themeActivity.M0 && i != themeActivity.N0 && i != themeActivity.m0) {
                            if (i == themeActivity.i0) {
                                return 6;
                            }
                            if (i != themeActivity.b0 && i != themeActivity.K && i != themeActivity.I) {
                                i2 = themeActivity.raiseToListenRow;
                                if (i != i2) {
                                    i3 = themeActivity.pauseOnRecordRow;
                                    if (i != i3 && i != themeActivity.H) {
                                        i4 = themeActivity.pauseOnMediaRow;
                                        if (i != i4 && i != themeActivity.J) {
                                            i5 = themeActivity.sensitiveContentRow;
                                            if (i != i5) {
                                                i6 = themeActivity.textSizeRow;
                                                if (i == i6) {
                                                    return 8;
                                                }
                                                if (i != themeActivity.u0) {
                                                    i7 = themeActivity.nightThemeRow;
                                                    if (i != i7) {
                                                        i8 = themeActivity.browserRow;
                                                        if (i != i8) {
                                                            if (i == themeActivity.w0) {
                                                                return 11;
                                                            }
                                                            if (i != themeActivity.y0) {
                                                                i9 = themeActivity.bubbleRadiusRow;
                                                                if (i != i9) {
                                                                    i10 = themeActivity.backgroundRow;
                                                                    if (i != i10 && i != themeActivity.F0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.H0) {
                                                                                    if (i == themeActivity.B0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.E0) {
                                                                                        return 16;
                                                                                    }
                                                                                    if (i == themeActivity.x0) {
                                                                                        return 17;
                                                                                    }
                                                                                    if (i != themeActivity.L && i != themeActivity.M) {
                                                                                        i14 = themeActivity.appIconSelectorRow;
                                                                                        if (i != i14) {
                                                                                            i15 = themeActivity.changeUserColor;
                                                                                            if (i == i15) {
                                                                                                return 21;
                                                                                            }
                                                                                            if (i == themeActivity.n0) {
                                                                                                return 22;
                                                                                            }
                                                                                            if (i == themeActivity.o0) {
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
    public final void t(ci9 ci9Var, int i) {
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
        int i16 = ci9Var.f;
        View view = ci9Var.a;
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
                                                            qy7 qy7Var = (qy7) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    qy7Var.b(fj6.M0(2131748851, null), fj6.M0(2131748850, null), 2131232044, themeActivity.getMessagesController().U2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (yle.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = yle.A0();
                                                            } else {
                                                                M03 = fj6.M0(2131753737, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = yle.o;
                                                                if (i17 == 1) {
                                                                    M04 = fj6.M0(2131753741, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = fj6.M0(2131753740, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = fj6.M0(2131753750, "AutoNightAdaptive");
                                                                }
                                                                M03 = zt6.o(M04, " ", M03);
                                                            }
                                                            qy7Var.b(fj6.M0(2131753738, "AutoNightTheme"), M03, 2131231856, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.J1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            ch9 ch9Var = (ch9) view;
                                                            d0 d0Var = (d0) ch9Var.getAdapter();
                                                            d0Var.f();
                                                            int indexOf = d0Var.e.indexOf(d0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = d0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((xb6) ch9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - nm.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                pme pmeVar = (pme) view;
                                                if (themeActivity.p0 == 1) {
                                                    i13 = 2131748073;
                                                } else {
                                                    i13 = 2131748075;
                                                }
                                                pmeVar.d(fj6.M0(i13, null), false);
                                                return;
                                            }
                                            ((qd8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        oc9 oc9Var = (oc9) view;
                                        if (i == themeActivity.L) {
                                            oc9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            oc9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((vf3) view).a();
                                    return;
                                }
                                pie pieVar = (pie) view;
                                pieVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    pieVar.setSubtitle(null);
                                    int i18 = yle.k6;
                                    pieVar.g(i18, i18);
                                    String M05 = fj6.M0(2131752493, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    pieVar.o(2131232081, M05, z2);
                                    return;
                                } else if (i != themeActivity.F0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                pieVar.g(yle.D5, yle.A6);
                                                pieVar.o(2131232053, fj6.M0(2131744277, null), true);
                                                pieVar.setSubtitle(fj6.M0(2131744276, null));
                                                pieVar.s = 64;
                                                pieVar.x = (byte) 60;
                                                pieVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.H0) {
                                                pieVar.g(yle.D5, yle.A6);
                                                pieVar.o(2131232052, fj6.M0(2131744724, null), false);
                                                pieVar.setSubtitle(fj6.M0(2131744750, null));
                                                pieVar.s = 64;
                                                pieVar.x = (byte) 60;
                                                pieVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        pieVar.g(yle.D5, yle.A6);
                                        pieVar.o(2131232029, fj6.M0(2131748502, null), true);
                                        pieVar.setSubtitle(fj6.M0(2131748501, null));
                                        pieVar.x = (byte) 60;
                                        pieVar.s = 64;
                                        pieVar.y = 20;
                                        return;
                                    }
                                    pieVar.setSubtitle(null);
                                    int i19 = yle.k6;
                                    pieVar.g(i19, i19);
                                    pieVar.o(2131232112, fj6.M0(2131751635, null), false);
                                    return;
                                } else {
                                    pieVar.setSubtitle(null);
                                    int i20 = yle.k6;
                                    pieVar.g(i20, i20);
                                    pieVar.o(2131232415, fj6.M0(2131751204, null), true);
                                    return;
                                }
                            }
                            tie tieVar = (tie) view;
                            if (i == themeActivity.b0) {
                                tieVar.f(fj6.M0(2131753745, "AutoNightLocation"), yle.p, true);
                                return;
                            } else if (i == themeActivity.R) {
                                tieVar.f(fj6.M0(2131751080, "EnableAnimations"), mk7.g1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.K) {
                                tieVar.f(fj6.M0(2131745155, "SendByEnter"), mk7.g1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.I) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    tieVar.g(fj6.M0(2131745958, "RaiseToListen"), fj6.M0(2131745957, "RaiseToListenInfo"), apa.n0, true, true);
                                    return;
                                } else if (i != themeActivity.J) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            tieVar.f(fj6.M0(2131746964, null), apa.A0, true);
                                            return;
                                        } else if (i != themeActivity.H) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                tieVar.g(fj6.M0(2131744853, null), fj6.M0(2131744852, null), themeActivity.getMessagesController().l5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            tieVar.g(fj6.M0(2131751361, "DirectShare"), fj6.M0(2131751360, "DirectShareInfo"), apa.s0, false, true);
                                            return;
                                        }
                                    }
                                    tieVar.g(fj6.M0(2131746963, null), fj6.M0(2131746962, "PauseMusicOnRecordInfo"), apa.z0, true, true);
                                    return;
                                } else {
                                    tieVar.g(fj6.M0(2131747785, "NextMediaTap"), fj6.M0(2131747784, "NextMediaTapInfo"), apa.o0, true, true);
                                    return;
                                }
                            } else {
                                tieVar.g(fj6.M0(2131745956, "RaiseToSpeak"), fj6.M0(2131745955, "RaiseToSpeakInfo"), apa.m0, true, true);
                                return;
                            }
                        }
                        ((u01) view).setProgress(yle.q);
                        return;
                    }
                    bm5 bm5Var = (bm5) view;
                    if (i == themeActivity.a0) {
                        bm5Var.setText(fj6.M0(2131753742, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.h0) {
                        bm5Var.setText(fj6.M0(2131753749, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.k0) {
                        bm5Var.setText(fj6.M0(2131753743, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        bm5Var.setText(fj6.M0(2131745512, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.q0) {
                        if (themeActivity.f == 3) {
                            bm5Var.setText(fj6.M0(2131752782, "BuildMyOwnTheme"));
                            return;
                        } else {
                            bm5Var.setText(fj6.M0(2131751934, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        bm5Var.setText(fj6.M0(2131743606, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.t0) {
                        bm5Var.setText(fj6.M0(2131752149, "ChatList"));
                        return;
                    } else if (i == themeActivity.r0) {
                        bm5Var.setText(fj6.M0(2131752783, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.A0) {
                        bm5Var.setText(fj6.M0(2131752146, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.D0) {
                        bm5Var.setText(fj6.M0(2131745174, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.P0) {
                        bm5Var.setText(fj6.M0(2131754193, null));
                        return;
                    } else if (i == themeActivity.N0) {
                        bm5Var.setText(fj6.M0(2131747297, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.M0) {
                        bm5Var.setText(fj6.M0(2131748266, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.m0) {
                        bm5Var.setText(fj6.M0(2131748077, null));
                        return;
                    } else {
                        return;
                    }
                }
                ape apeVar = (ape) view;
                if (i == themeActivity.V) {
                    String M06 = fj6.M0(2131753747, "AutoNightDisabled");
                    if (yle.o == 0) {
                        z2 = true;
                    }
                    apeVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.W) {
                    String M07 = fj6.M0(2131753741, "AutoNightScheduled");
                    if (yle.o == 1) {
                        z2 = true;
                    }
                    apeVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.X) {
                    String M08 = fj6.M0(2131753750, "AutoNightAdaptive");
                    if (yle.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.Y != -1) {
                        z2 = true;
                    }
                    apeVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.Y) {
                    String M09 = fj6.M0(2131753740, "AutoNightSystemDefault");
                    if (yle.o != 3) {
                        z3 = false;
                    }
                    apeVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            fje fjeVar = (fje) view;
            fjeVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                fjeVar.setText(fj6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (yle.q * 100.0f))));
                return;
            } else if (i == themeActivity.d0) {
                fjeVar.setText(ThemeActivity.F0());
                return;
            } else if (i == themeActivity.C0) {
                fjeVar.setText(fj6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                fjeVar.setText(fj6.M0(2131748501, "LiteModeInfo"));
                return;
            } else {
                fjeVar.setFixedSize(12);
                fjeVar.setText("");
                return;
            }
        }
        nke nkeVar = (nke) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (yle.o != 0 && yle.J != null) {
                nkeVar.c(fj6.M0(2131753738, null), yle.A0(), false, false);
            } else {
                nkeVar.c(fj6.M0(2131753738, null), fj6.M0(2131753737, null), false, false);
            }
        } else if (i == themeActivity.e0) {
            int i21 = yle.r;
            int i22 = i21 / 60;
            nkeVar.c(fj6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i22), Integer.valueOf(i21 - (i22 * 60))), false, true);
        } else if (i == themeActivity.f0) {
            int i23 = yle.s;
            int i24 = i23 / 60;
            nkeVar.c(fj6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i24), Integer.valueOf(i23 - (i24 * 60))), false, false);
        } else if (i == themeActivity.c0) {
            nkeVar.c(fj6.M0(2131753735, "AutoNightUpdateLocation"), yle.w, false, false);
        } else if (i == themeActivity.U) {
            int i25 = mk7.g1().getInt("sortContactsBy", 0);
            if (i25 == 0) {
                M02 = fj6.M0(2131751523, "Default");
            } else if (i25 == 1) {
                M02 = fj6.M0(2131744781, "FirstName");
            } else {
                M02 = fj6.M0(2131744780, "LastName");
            }
            nkeVar.c(fj6.M0(2131744785, "SortBy"), M02, false, true);
        } else if (i == themeActivity.T) {
            nkeVar.b(fj6.M0(2131748906, "ImportContacts"), true);
        } else if (i == themeActivity.O) {
            int i26 = apa.o1;
            if (i26 == 0) {
                M0 = fj6.M0(2131751289, "DistanceUnitsAutomatic");
            } else if (i26 == 1) {
                M0 = fj6.M0(2131751288, "DistanceUnitsKilometers");
            } else {
                M0 = fj6.M0(2131751287, "DistanceUnitsMiles");
            }
            String M010 = fj6.M0(2131751290, "DistanceUnits");
            boolean z4 = themeActivity.W0;
            if (themeActivity.L0 < 0) {
                z3 = false;
            }
            nkeVar.c(M010, M0, z4, z3);
            themeActivity.W0 = false;
        } else if (i == themeActivity.P) {
            nkeVar.c(fj6.M0(2131745328, null), a6a.a().a, themeActivity.X0, false);
        } else if (i == themeActivity.Q) {
            String M011 = fj6.M0(2131748040, null);
            if (apa.p0) {
                i3 = 2131748038;
            } else {
                i3 = 2131748039;
            }
            nkeVar.c(M011, fj6.M0(i3, null), themeActivity.V0, false);
            themeActivity.V0 = false;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        float f2;
        le7 le7Var;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        lr5 lr5Var;
        int i7;
        int i8;
        int i9 = 3;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                le7Var = new nke(context);
                break;
            case 2:
                le7Var = new fje(context);
                break;
            case 3:
                le7Var = new tma(context, (y69) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                ane.X(textView, yle.A6, null);
                nu8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (fj6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = fj6.a0;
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
                if (z3) {
                    f2 = 21.0f;
                } else {
                    f2 = 23.0f;
                }
                frameLayout.addView(textView, euh.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                ane.s(imageView, yle.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232794);
                if (!fj6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, euh.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                le7Var = frameLayout;
                break;
            case 5:
                le7Var = new bm5(context);
                break;
            case 6:
                le7Var = new lme(this, context);
                break;
            case 7:
                le7Var = new tie(context);
                break;
            case 8:
                le7Var = new tme(themeActivity, context);
                break;
            case 9:
                frameLayout = new mme(context, (byte) 0);
                frameLayout.b = new gc2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(nm.M(21.0f), nm.M(10.0f), nm.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    gc2[] gc2VarArr = (gc2[]) frameLayout.b;
                    if (i11 < gc2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gc2 gc2Var = new gc2(context, (byte) 0);
                        gc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        gc2Var.e = textPaint;
                        gc2Var.setWillNotDraw(false);
                        gc2Var.c = z;
                        if (z) {
                            i4 = 2131752147;
                        } else {
                            i4 = 2131752148;
                        }
                        gc2Var.setContentDescription(fj6.M0(i4, null));
                        textPaint.setTextSize(nm.M(13.0f));
                        fc2 fc2Var = new fc2(gc2Var, context);
                        gc2Var.d = fc2Var;
                        fc2Var.setSize(nm.M(20.0f));
                        gc2Var.addView(fc2Var, euh.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = apa.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fc2Var.a(z2, false);
                        gc2VarArr[i11] = gc2Var;
                        gc2 gc2Var2 = ((gc2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(gc2Var2, euh.m(0.5f, -1, -1, i5, 0, 0));
                        ((gc2[]) frameLayout.b)[i11].setOnClickListener(new w6(frameLayout, z, (byte) 3));
                        i11++;
                    } else {
                        le7Var = frameLayout;
                        break;
                    }
                }
            case 10:
                le7Var = new qy7(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                nme nmeVar = new nme(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = nmeVar;
                nmeVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new oh9(-1, nm.M(148.0f)));
                le7Var = view;
                break;
            case 12:
                final ome omeVar = new ome(context, null, (byte) 0);
                omeVar.setFocusable(false);
                omeVar.setItemAnimator(null);
                omeVar.setLayoutAnimation(null);
                omeVar.setPadding(nm.M(11.0f), 0, nm.M(11.0f), 0);
                omeVar.setClipToPadding(false);
                xb6 xb6Var = new xb6();
                xb6Var.i1(0);
                omeVar.setLayoutManager(xb6Var);
                final d0 d0Var = new d0(themeActivity, context);
                omeVar.setAdapter(d0Var);
                omeVar.setOnItemClickListener(new qg9() {
                    @Override
                    public final void f(int i12, View view2) {
                        xle B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = c0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = yle.J;
                        } else {
                            B0 = yle.B0();
                        }
                        xle xleVar = B0;
                        d0 d0Var2 = d0Var;
                        if (i12 == d0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new ooe(xleVar, false, 1, false, z8));
                        } else {
                            wle wleVar = (wle) d0Var2.e.get(i12);
                            int i13 = xleVar.c0;
                            int i14 = wleVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                yle.K1(xleVar, z7, i14, view2);
                                y24.r(xleVar, wleVar.a);
                                yle.M1(themeActivity2);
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
                                themeActivity2.presentFragment(new ooe(xleVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = nm.M(52.0f);
                        int i15 = left - M;
                        ome omeVar2 = omeVar;
                        if (i15 < 0) {
                            omeVar2.C0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > omeVar2.getMeasuredWidth()) {
                                omeVar2.C0(i16 - omeVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = omeVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = omeVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                omeVar.setOnItemLongClickListener((sg9) new hv9(this, d0Var, (byte) 17));
                omeVar.setLayoutParams(new oh9(-1, nm.M(62.0f)));
                le7Var = omeVar;
                break;
            case 13:
                le7Var = new jme(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                le7Var = new pie(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                le7Var = new yqb(context, i6);
                break;
            case 16:
                lr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View ae8Var = new ae8(context, lr5Var, 0);
                ae8Var.setImportantForAccessibility(4);
                le7Var = ae8Var;
                break;
            case 17:
                View vf3Var = new vf3(context, themeActivity, themeActivity.f);
                vf3Var.setFocusable(false);
                vf3Var.setLayoutParams(new oh9(-1, -2));
                le7Var = vf3Var;
                break;
            case 19:
                le7Var = new oc9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? ch9Var = new ch9(context, null);
                ch9Var.i3 = new ArrayList();
                ch9Var.k3 = i7;
                ch9Var.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
                ch9Var.setFocusable(false);
                ch9Var.setItemAnimator(null);
                ch9Var.setLayoutAnimation(null);
                xb6 xb6Var2 = new xb6(0, false);
                ch9Var.j3 = xb6Var2;
                ch9Var.setLayoutManager(xb6Var2);
                ch9Var.setAdapter(new vs(ch9Var, (byte) 0));
                ch9Var.i(new ws(ch9Var, (byte) 0));
                ch9Var.setOnItemClickListener(new us((Object) ch9Var, themeActivity, context, (byte) 0));
                ch9Var.I1();
                le7Var = ch9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                le7Var = new qd8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                le7 le7Var2 = new le7(context);
                le7Var2.setDelegate(new hv9(this, le7Var2, (byte) 16));
                le7Var = le7Var2;
                break;
            case 23:
                ?? fjeVar = new fje(context);
                fjeVar.H = -1;
                fjeVar.I = 1.0f;
                le7Var = fjeVar;
                break;
        }
        return new ci9(le7Var);
    }

    @Override
    public final void y(ci9 ci9Var) {
        boolean z;
        if (ci9Var.f == 4) {
            ape apeVar = (ape) ci9Var.a;
            if (ci9Var.b() == yle.o) {
                z = true;
            } else {
                z = false;
            }
            apeVar.setTypeChecked(z);
        }
    }
}
