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
public final class f0 extends fg9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
    public final void t(hh9 hh9Var, int i) {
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
        int i16 = hh9Var.f;
        View view = hh9Var.a;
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
                                                            fx7 fx7Var = (fx7) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    fx7Var.b(ki6.M0(2131748930, null), ki6.M0(2131748929, null), 2131232039, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (gyb.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = gyb.z0();
                                                            } else {
                                                                M03 = ki6.M0(2131753769, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = gyb.o;
                                                                if (i17 == 1) {
                                                                    M04 = ki6.M0(2131753773, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = ki6.M0(2131753772, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = ki6.M0(2131753782, "AutoNightAdaptive");
                                                                }
                                                                M03 = jo4.x(M04, " ", M03);
                                                            }
                                                            fx7Var.b(ki6.M0(2131753770, "AutoNightTheme"), M03, 2131231851, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            gg9 gg9Var = (gg9) view;
                                                            g0 g0Var = (g0) gg9Var.getAdapter();
                                                            g0Var.f();
                                                            int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = g0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((qb6) gg9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                xyb xybVar = (xyb) view;
                                                int i18 = themeActivity.m0;
                                                if (i18 == 1) {
                                                    i13 = 2131748183;
                                                } else if (i18 == 2) {
                                                    i13 = 2131748185;
                                                } else {
                                                    i13 = 2131748187;
                                                }
                                                xybVar.d(ki6.M0(i13, null), false);
                                                return;
                                            }
                                            ((dc8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        mb9 mb9Var = (mb9) view;
                                        if (i == themeActivity.I) {
                                            mb9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            mb9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((vf3) view).a();
                                    return;
                                }
                                avb avbVar = (avb) view;
                                avbVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    avbVar.setSubtitle(null);
                                    int i19 = gyb.k6;
                                    avbVar.g(i19, i19);
                                    String M05 = ki6.M0(2131752525, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    avbVar.o(2131232076, M05, z2);
                                    return;
                                } else if (i != themeActivity.C0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                avbVar.g(gyb.D5, gyb.A6);
                                                avbVar.o(2131232048, ki6.M0(2131744417, null), true);
                                                avbVar.setSubtitle(ki6.M0(2131744416, null));
                                                avbVar.s = 64;
                                                avbVar.x = (byte) 60;
                                                avbVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.E0) {
                                                avbVar.g(gyb.D5, gyb.A6);
                                                avbVar.o(2131232047, ki6.M0(2131744864, null), false);
                                                avbVar.setSubtitle(ki6.M0(2131744890, null));
                                                avbVar.s = 64;
                                                avbVar.x = (byte) 60;
                                                avbVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        avbVar.g(gyb.D5, gyb.A6);
                                        avbVar.o(2131232024, ki6.M0(2131748584, null), true);
                                        avbVar.setSubtitle(ki6.M0(2131748583, null));
                                        avbVar.x = (byte) 60;
                                        avbVar.s = 64;
                                        avbVar.y = 20;
                                        return;
                                    }
                                    avbVar.setSubtitle(null);
                                    int i20 = gyb.k6;
                                    avbVar.g(i20, i20);
                                    avbVar.o(2131232107, ki6.M0(2131751671, null), false);
                                    return;
                                } else {
                                    avbVar.setSubtitle(null);
                                    int i21 = gyb.k6;
                                    avbVar.g(i21, i21);
                                    avbVar.o(2131232410, ki6.M0(2131751240, null), true);
                                    return;
                                }
                            }
                            evb evbVar = (evb) view;
                            if (i == themeActivity.Y) {
                                evbVar.f(ki6.M0(2131753777, "AutoNightLocation"), gyb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                evbVar.f(ki6.M0(2131751116, "EnableAnimations"), oj7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                evbVar.f(ki6.M0(2131745266, "SendByEnter"), oj7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    evbVar.g(ki6.M0(2131746069, "RaiseToListen"), ki6.M0(2131746068, "RaiseToListenInfo"), joa.o0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            evbVar.f(ki6.M0(2131747074, null), joa.B0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                evbVar.g(ki6.M0(2131744964, null), ki6.M0(2131744963, null), themeActivity.getMessagesController().h5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            evbVar.g(ki6.M0(2131751397, "DirectShare"), ki6.M0(2131751396, "DirectShareInfo"), joa.t0, false, true);
                                            return;
                                        }
                                    }
                                    evbVar.g(ki6.M0(2131747073, null), ki6.M0(2131747072, "PauseMusicOnRecordInfo"), joa.A0, true, true);
                                    return;
                                } else {
                                    evbVar.g(ki6.M0(2131747895, "NextMediaTap"), ki6.M0(2131747894, "NextMediaTapInfo"), joa.p0, true, true);
                                    return;
                                }
                            } else {
                                evbVar.g(ki6.M0(2131746067, "RaiseToSpeak"), ki6.M0(2131746066, "RaiseToSpeakInfo"), joa.n0, true, true);
                                return;
                            }
                        }
                        ((l01) view).setProgress(gyb.q);
                        return;
                    }
                    yl5 yl5Var = (yl5) view;
                    if (i == themeActivity.X) {
                        yl5Var.setText(ki6.M0(2131753774, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        yl5Var.setText(ki6.M0(2131753781, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        yl5Var.setText(ki6.M0(2131753775, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        yl5Var.setText(ki6.M0(2131745623, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.n0) {
                        if (themeActivity.f == 3) {
                            yl5Var.setText(ki6.M0(2131752814, "BuildMyOwnTheme"));
                            return;
                        } else {
                            yl5Var.setText(ki6.M0(2131751970, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        yl5Var.setText(ki6.M0(2131743747, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.q0) {
                        yl5Var.setText(ki6.M0(2131752184, "ChatList"));
                        return;
                    } else if (i == themeActivity.o0) {
                        yl5Var.setText(ki6.M0(2131752815, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.x0) {
                        yl5Var.setText(ki6.M0(2131752181, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.A0) {
                        yl5Var.setText(ki6.M0(2131745285, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.M0) {
                        yl5Var.setText(ki6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.K0) {
                        yl5Var.setText(ki6.M0(2131747407, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.J0) {
                        yl5Var.setText(ki6.M0(2131748378, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.j0) {
                        yl5Var.setText(ki6.M0(2131748189, null));
                        return;
                    } else {
                        return;
                    }
                }
                m1c m1cVar = (m1c) view;
                if (i == themeActivity.S) {
                    String M06 = ki6.M0(2131753779, "AutoNightDisabled");
                    if (gyb.o == 0) {
                        z2 = true;
                    }
                    m1cVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = ki6.M0(2131753773, "AutoNightScheduled");
                    if (gyb.o == 1) {
                        z2 = true;
                    }
                    m1cVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = ki6.M0(2131753782, "AutoNightAdaptive");
                    if (gyb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    m1cVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = ki6.M0(2131753772, "AutoNightSystemDefault");
                    if (gyb.o != 3) {
                        z3 = false;
                    }
                    m1cVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            qvb qvbVar = (qvb) view;
            qvbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                qvbVar.setText(ki6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (gyb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                qvbVar.setText(ThemeActivity.y0());
                return;
            } else if (i == themeActivity.z0) {
                qvbVar.setText(ki6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.L0) {
                qvbVar.setText(ki6.M0(2131748583, "LiteModeInfo"));
                return;
            } else {
                qvbVar.setFixedSize(12);
                qvbVar.setText("");
                return;
            }
        }
        ywb ywbVar = (ywb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (gyb.o != 0 && gyb.J != null) {
                ywbVar.c(ki6.M0(2131753770, null), gyb.z0(), false, false);
            } else {
                ywbVar.c(ki6.M0(2131753770, null), ki6.M0(2131753769, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i22 = gyb.r;
            int i23 = i22 / 60;
            ywbVar.c(ki6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i24 = gyb.s;
            int i25 = i24 / 60;
            ywbVar.c(ki6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i25), Integer.valueOf(i24 - (i25 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            ywbVar.c(ki6.M0(2131753767, "AutoNightUpdateLocation"), gyb.w, false, false);
        } else if (i == themeActivity.R) {
            int i26 = oj7.e1().getInt("sortContactsBy", 0);
            if (i26 == 0) {
                M02 = ki6.M0(2131751559, "Default");
            } else if (i26 == 1) {
                M02 = ki6.M0(2131744921, "FirstName");
            } else {
                M02 = ki6.M0(2131744920, "LastName");
            }
            ywbVar.c(ki6.M0(2131744925, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            ywbVar.b(ki6.M0(2131748985, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i27 = joa.o1;
            if (i27 == 0) {
                M0 = ki6.M0(2131751325, "DistanceUnitsAutomatic");
            } else if (i27 == 1) {
                M0 = ki6.M0(2131751324, "DistanceUnitsKilometers");
            } else {
                M0 = ki6.M0(2131751323, "DistanceUnitsMiles");
            }
            String M010 = ki6.M0(2131751326, "DistanceUnits");
            boolean z4 = themeActivity.T0;
            if (themeActivity.I0 < 0) {
                z3 = false;
            }
            ywbVar.c(M010, M0, z4, z3);
            themeActivity.T0 = false;
        } else if (i == themeActivity.M) {
            ywbVar.c(ki6.M0(2131745439, null), b5a.a().a, themeActivity.U0, false);
        } else if (i == themeActivity.N) {
            String M011 = ki6.M0(2131748150, null);
            if (joa.q0) {
                i3 = 2131748148;
            } else {
                i3 = 2131748149;
            }
            ywbVar.c(M011, ki6.M0(i3, null), themeActivity.S0, false);
            themeActivity.S0 = false;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        qd7 qd7Var;
        int i6;
        ir5 ir5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                qd7Var = new ywb(context);
                break;
            case 2:
                qd7Var = new qvb(context);
                break;
            case 3:
                qd7Var = new cma(context, (ss9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                izb.X(textView, gyb.A6, null);
                ft8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (ki6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = ki6.a0;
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
                frameLayout.addView(textView, l3f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                izb.s(imageView, gyb.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232789);
                if (!ki6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, l3f.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                qd7Var = frameLayout;
                break;
            case 5:
                qd7Var = new yl5(context);
                break;
            case 6:
                qd7Var = new tyb(this, context);
                break;
            case 7:
                qd7Var = new evb(context);
                break;
            case 8:
                qd7Var = new bzb(themeActivity, context);
                break;
            case 9:
                frameLayout = new uyb(context, (byte) 0);
                frameLayout.b = new rc2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    rc2[] rc2VarArr = (rc2[]) frameLayout.b;
                    if (i11 >= rc2VarArr.length) {
                        qd7Var = frameLayout;
                        break;
                    } else {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        rc2 rc2Var = new rc2(context, (byte) 0);
                        rc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        rc2Var.e = textPaint;
                        rc2Var.setWillNotDraw(false);
                        rc2Var.c = z;
                        if (z) {
                            i4 = 2131752182;
                        } else {
                            i4 = 2131752183;
                        }
                        rc2Var.setContentDescription(ki6.M0(i4, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        qc2 qc2Var = new qc2(rc2Var, context);
                        rc2Var.d = qc2Var;
                        qc2Var.setSize(bm.M(20.0f));
                        rc2Var.addView(qc2Var, l3f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = joa.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        qc2Var.a(z2, false);
                        rc2VarArr[i11] = rc2Var;
                        rc2 rc2Var2 = ((rc2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(rc2Var2, l3f.m(0.5f, -1, -1, i5, 0, 0));
                        ((rc2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    }
                }
            case 10:
                qd7Var = new fx7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                vyb vybVar = new vyb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = vybVar;
                vybVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new tg9(-1, bm.M(148.0f)));
                qd7Var = view;
                break;
            case 12:
                final wyb wybVar = new wyb(context, null, (byte) 0);
                wybVar.setFocusable(false);
                wybVar.setItemAnimator(null);
                wybVar.setLayoutAnimation(null);
                wybVar.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                wybVar.setClipToPadding(false);
                qb6 qb6Var = new qb6();
                qb6Var.i1(0);
                wybVar.setLayoutManager(qb6Var);
                final g0 g0Var = new g0(themeActivity, context);
                wybVar.setAdapter(g0Var);
                wybVar.setOnItemClickListener(new uf9() {
                    @Override
                    public final void c(int i12, View view2) {
                        fyb A0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            A0 = gyb.J;
                        } else {
                            A0 = gyb.A0();
                        }
                        fyb fybVar = A0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new a1c(fybVar, false, 1, false, z8));
                        } else {
                            eyb eybVar = (eyb) g0Var2.e.get(i12);
                            int i13 = fybVar.Z;
                            int i14 = eybVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                gyb.J1(fybVar, z7, i14, view2);
                                f24.q(fybVar, eybVar.a);
                                gyb.L1(themeActivity2);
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
                                themeActivity2.presentFragment(new a1c(fybVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = bm.M(52.0f);
                        int i15 = left - M;
                        wyb wybVar2 = wybVar;
                        if (i15 < 0) {
                            wybVar2.B0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > wybVar2.getMeasuredWidth()) {
                                wybVar2.B0(i16 - wybVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = wybVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = wybVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                wybVar.setOnItemLongClickListener((wf9) new a1a(this, g0Var, (byte) 14));
                wybVar.setLayoutParams(new tg9(-1, bm.M(62.0f)));
                qd7Var = wybVar;
                break;
            case 13:
                frameLayout = new ryb(themeActivity, context);
                qd7Var = frameLayout;
                break;
            case 14:
            case 18:
            default:
                qd7Var = new avb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new sqb(context, i6);
                qd7Var = frameLayout;
                break;
            case 16:
                ir5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                frameLayout = new oc8(context, ir5Var, 0);
                frameLayout.setImportantForAccessibility(4);
                qd7Var = frameLayout;
                break;
            case 17:
                frameLayout = new vf3(context, themeActivity, themeActivity.f);
                frameLayout.setFocusable(false);
                frameLayout.setLayoutParams(new tg9(-1, -2));
                qd7Var = frameLayout;
                break;
            case 19:
                qd7Var = new mb9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new gg9(context, null);
                frameLayout.g3 = new ArrayList();
                frameLayout.i3 = i7;
                frameLayout.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                frameLayout.setFocusable(false);
                frameLayout.setItemAnimator(null);
                frameLayout.setLayoutAnimation(null);
                qb6 qb6Var2 = new qb6(0, false);
                frameLayout.h3 = qb6Var2;
                frameLayout.setLayoutManager(qb6Var2);
                frameLayout.setAdapter(new js(frameLayout, (byte) 0));
                frameLayout.i(new ks(frameLayout, (byte) 0));
                frameLayout.setOnItemClickListener(new is((Object) frameLayout, themeActivity, context, (byte) 0));
                frameLayout.G1();
                qd7Var = frameLayout;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                qd7Var = new dc8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                qd7 qd7Var2 = new qd7(context);
                qd7Var2.setDelegate(new a1a(this, qd7Var2, (byte) 13));
                qd7Var = qd7Var2;
                break;
            case 23:
                ?? qvbVar = new qvb(context);
                qvbVar.E = -1;
                qvbVar.F = 1.0f;
                qd7Var = qvbVar;
                break;
        }
        return new hh9(qd7Var);
    }

    @Override
    public final void y(hh9 hh9Var) {
        boolean z;
        if (hh9Var.f == 4) {
            m1c m1cVar = (m1c) hh9Var.a;
            if (hh9Var.b() == gyb.o) {
                z = true;
            } else {
                z = false;
            }
            m1cVar.setTypeChecked(z);
        }
    }
}
