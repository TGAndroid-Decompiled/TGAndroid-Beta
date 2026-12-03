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
public final class f0 extends kc9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.L0;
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
            if (i != themeActivity.g0 && i != themeActivity.a0 && i != themeActivity.w0 && i != themeActivity.C0 && i != themeActivity.I0) {
                if (i != themeActivity.s0 && i != themeActivity.W && i != themeActivity.d0 && i != themeActivity.P && i != themeActivity.i0 && i != themeActivity.o0 && i != themeActivity.l0 && i != themeActivity.K && i != themeActivity.K0 && i != themeActivity.A0 && i != themeActivity.D0 && i != themeActivity.E0 && i != themeActivity.F0) {
                    if (i != themeActivity.S && i != themeActivity.T && i != themeActivity.U && i != themeActivity.V) {
                        if (i != themeActivity.X && i != themeActivity.e0 && i != themeActivity.h0 && i != themeActivity.y && i != themeActivity.j0 && i != themeActivity.x && i != themeActivity.m0 && i != themeActivity.k0 && i != themeActivity.u0 && i != themeActivity.x0 && i != themeActivity.J0 && i != themeActivity.G0 && i != themeActivity.H0) {
                            if (i == themeActivity.f0) {
                                return 6;
                            }
                            if (i != themeActivity.Y && i != themeActivity.H && i != themeActivity.F) {
                                i2 = themeActivity.raiseToListenRow;
                                if (i != i2) {
                                    i3 = themeActivity.pauseOnRecordRow;
                                    if (i != i3 && i != themeActivity.E && i != themeActivity.t0) {
                                        i4 = themeActivity.pauseOnMediaRow;
                                        if (i != i4 && i != themeActivity.G) {
                                            i5 = themeActivity.sensitiveContentRow;
                                            if (i != i5) {
                                                i6 = themeActivity.textSizeRow;
                                                if (i == i6) {
                                                    return 8;
                                                }
                                                if (i != themeActivity.n0) {
                                                    i7 = themeActivity.nightThemeRow;
                                                    if (i != i7) {
                                                        i8 = themeActivity.browserRow;
                                                        if (i != i8) {
                                                            if (i == themeActivity.p0) {
                                                                return 11;
                                                            }
                                                            if (i != themeActivity.r0) {
                                                                i9 = themeActivity.bubbleRadiusRow;
                                                                if (i != i9) {
                                                                    i10 = themeActivity.backgroundRow;
                                                                    if (i != i10 && i != themeActivity.z0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.B0) {
                                                                                    if (i == themeActivity.v0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.y0) {
                                                                                        return 16;
                                                                                    }
                                                                                    if (i == themeActivity.q0) {
                                                                                        return 17;
                                                                                    }
                                                                                    if (i != themeActivity.I && i != themeActivity.J) {
                                                                                        i14 = themeActivity.appIconSelectorRow;
                                                                                        if (i != i14) {
                                                                                            i15 = themeActivity.changeUserColor;
                                                                                            if (i == i15) {
                                                                                                return 21;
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
    public final void t(od9 od9Var, int i) {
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
        String M03;
        String M04;
        int i15 = od9Var.f;
        View view = od9Var.a;
        ThemeActivity themeActivity = this.e;
        boolean z2 = false;
        boolean z3 = true;
        if (i15 != 1) {
            if (i15 != 2) {
                if (i15 != 4) {
                    if (i15 != 5) {
                        if (i15 != 6) {
                            if (i15 != 7) {
                                if (i15 != 14) {
                                    if (i15 != 17) {
                                        if (i15 != 19) {
                                            if (i15 != 21) {
                                                switch (i15) {
                                                    case 10:
                                                        pt7 pt7Var = (pt7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                pt7Var.b(of6.M0(2131748955, null), of6.M0(2131748954, null), 2131232037, themeActivity.getMessagesController().R2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (wtb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = wtb.A0();
                                                        } else {
                                                            M03 = of6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = wtb.o;
                                                            if (i16 == 1) {
                                                                M04 = of6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = of6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = of6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = ig4.y(M04, " ", M03);
                                                        }
                                                        pt7Var.b(of6.M0(2131753769, "AutoNightTheme"), M03, 2131231850, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        lc9 lc9Var = (lc9) view;
                                                        g0 g0Var = (g0) lc9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((u86) lc9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - ol.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((j88) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        q79 q79Var = (q79) view;
                                        if (i == themeActivity.I) {
                                            q79Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            q79Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((ze3) view).a();
                                    return;
                                }
                                pqb pqbVar = (pqb) view;
                                pqbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    pqbVar.setSubtitle(null);
                                    int i17 = wtb.q6;
                                    pqbVar.g(i17, i17);
                                    String M05 = of6.M0(2131752523, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    pqbVar.o(2131232074, M05, z2);
                                    return;
                                } else if (i != themeActivity.z0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                pqbVar.g(wtb.J5, wtb.G6);
                                                pqbVar.o(2131232046, of6.M0(2131744500, null), true);
                                                pqbVar.setSubtitle(of6.M0(2131744499, null));
                                                pqbVar.s = 64;
                                                pqbVar.w = (byte) 60;
                                                pqbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.B0) {
                                                pqbVar.g(wtb.J5, wtb.G6);
                                                pqbVar.o(2131232045, of6.M0(2131744945, null), false);
                                                pqbVar.setSubtitle(of6.M0(2131744971, null));
                                                pqbVar.s = 64;
                                                pqbVar.w = (byte) 60;
                                                pqbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        pqbVar.g(wtb.J5, wtb.G6);
                                        pqbVar.o(2131232022, of6.M0(2131748609, null), true);
                                        pqbVar.setSubtitle(of6.M0(2131748608, null));
                                        pqbVar.w = (byte) 60;
                                        pqbVar.s = 64;
                                        pqbVar.x = 20;
                                        return;
                                    }
                                    pqbVar.setSubtitle(null);
                                    int i18 = wtb.q6;
                                    pqbVar.g(i18, i18);
                                    pqbVar.o(2131232105, of6.M0(2131751669, null), false);
                                    return;
                                } else {
                                    pqbVar.setSubtitle(null);
                                    int i19 = wtb.q6;
                                    pqbVar.g(i19, i19);
                                    pqbVar.o(2131232408, of6.M0(2131751238, null), true);
                                    return;
                                }
                            }
                            tqb tqbVar = (tqb) view;
                            if (i == themeActivity.Y) {
                                tqbVar.f(of6.M0(2131753776, "AutoNightLocation"), wtb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                tqbVar.f(of6.M0(2131751114, "EnableAnimations"), yg7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                tqbVar.f(of6.M0(2131745347, "SendByEnter"), yg7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    tqbVar.g(of6.M0(2131746141, "RaiseToListen"), of6.M0(2131746140, "RaiseToListenInfo"), lka.o0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            tqbVar.f(of6.M0(2131747146, null), lka.B0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                tqbVar.g(of6.M0(2131745045, null), of6.M0(2131745044, null), themeActivity.getMessagesController().f5(), true, true);
                                                return;
                                            } else if (i == themeActivity.t0) {
                                                tqbVar.f(of6.M0(2131753660, "BlurInChat"), lka.f(), true);
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            tqbVar.g(of6.M0(2131751395, "DirectShare"), of6.M0(2131751394, "DirectShareInfo"), lka.t0, false, true);
                                            return;
                                        }
                                    }
                                    tqbVar.g(of6.M0(2131747145, null), of6.M0(2131747144, "PauseMusicOnRecordInfo"), lka.A0, true, true);
                                    return;
                                } else {
                                    tqbVar.g(of6.M0(2131747967, "NextMediaTap"), of6.M0(2131747966, "NextMediaTapInfo"), lka.p0, true, true);
                                    return;
                                }
                            } else {
                                tqbVar.g(of6.M0(2131746139, "RaiseToSpeak"), of6.M0(2131746138, "RaiseToSpeakInfo"), lka.n0, true, true);
                                return;
                            }
                        }
                        ((a01) view).setProgress(wtb.q);
                        return;
                    }
                    fj5 fj5Var = (fj5) view;
                    if (i == themeActivity.X) {
                        fj5Var.setText(of6.M0(2131753773, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        fj5Var.setText(of6.M0(2131753780, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        fj5Var.setText(of6.M0(2131753774, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        fj5Var.setText(of6.M0(2131745698, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            fj5Var.setText(of6.M0(2131752812, "BuildMyOwnTheme"));
                            return;
                        } else {
                            fj5Var.setText(of6.M0(2131751968, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        fj5Var.setText(of6.M0(2131743830, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        fj5Var.setText(of6.M0(2131752182, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        fj5Var.setText(of6.M0(2131752813, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.u0) {
                        fj5Var.setText(of6.M0(2131752179, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.x0) {
                        fj5Var.setText(of6.M0(2131745366, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.J0) {
                        fj5Var.setText(of6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.H0) {
                        fj5Var.setText(of6.M0(2131747479, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.G0) {
                        fj5Var.setText(of6.M0(2131748403, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                xwb xwbVar = (xwb) view;
                if (i == themeActivity.S) {
                    String M06 = of6.M0(2131753778, "AutoNightDisabled");
                    if (wtb.o == 0) {
                        z2 = true;
                    }
                    xwbVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = of6.M0(2131753772, "AutoNightScheduled");
                    if (wtb.o == 1) {
                        z2 = true;
                    }
                    xwbVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = of6.M0(2131753781, "AutoNightAdaptive");
                    if (wtb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    xwbVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = of6.M0(2131753771, "AutoNightSystemDefault");
                    if (wtb.o != 3) {
                        z3 = false;
                    }
                    xwbVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            frb frbVar = (frb) view;
            frbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                frbVar.setText(of6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (wtb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                frbVar.setText(ThemeActivity.x0());
                return;
            } else if (i == themeActivity.w0) {
                frbVar.setText(of6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                frbVar.setText(of6.M0(2131748608, "LiteModeInfo"));
                return;
            } else {
                frbVar.setFixedSize(12);
                frbVar.setText("");
                return;
            }
        }
        nsb nsbVar = (nsb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (wtb.o != 0 && wtb.J != null) {
                nsbVar.c(of6.M0(2131753769, null), wtb.A0(), false, false);
            } else {
                nsbVar.c(of6.M0(2131753769, null), of6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = wtb.r;
            int i21 = i20 / 60;
            nsbVar.c(of6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = wtb.s;
            int i23 = i22 / 60;
            nsbVar.c(of6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            nsbVar.c(of6.M0(2131753766, "AutoNightUpdateLocation"), wtb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = yg7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = of6.M0(2131751557, "Default");
            } else if (i24 == 1) {
                M02 = of6.M0(2131745002, "FirstName");
            } else {
                M02 = of6.M0(2131745001, "LastName");
            }
            nsbVar.c(of6.M0(2131745006, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            nsbVar.b(of6.M0(2131749010, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = lka.n1;
            if (i25 == 0) {
                M0 = of6.M0(2131751323, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = of6.M0(2131751322, "DistanceUnitsKilometers");
            } else {
                M0 = of6.M0(2131751321, "DistanceUnitsMiles");
            }
            String M010 = of6.M0(2131751324, "DistanceUnits");
            boolean z4 = themeActivity.Q0;
            if (themeActivity.F0 < 0) {
                z3 = false;
            }
            nsbVar.c(M010, M0, z4, z3);
            themeActivity.Q0 = false;
        } else if (i == themeActivity.M) {
            nsbVar.c(of6.M0(2131745514, null), l1a.a().a, themeActivity.R0, false);
        } else if (i == themeActivity.N) {
            String M011 = of6.M0(2131748182, null);
            if (lka.q0) {
                i3 = 2131748180;
            } else {
                i3 = 2131748181;
            }
            nsbVar.c(M011, of6.M0(i3, null), themeActivity.P0, false);
            themeActivity.P0 = false;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        mub mubVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        qo5 qo5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                mubVar = new nsb(context);
                break;
            case 2:
                mubVar = new frb(context);
                break;
            case 3:
                mubVar = new eia(context, (cn9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                uub.X(textView, wtb.G6, null);
                np8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (of6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = of6.a0;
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
                frameLayout.addView(textView, sye.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                uub.s(imageView, wtb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232782);
                if (!of6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, sye.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                mubVar = frameLayout;
                break;
            case 5:
                mubVar = new fj5(context);
                break;
            case 6:
                mubVar = new jub(this, context);
                break;
            case 7:
                mubVar = new tqb(context);
                break;
            case 8:
                mubVar = new nub(themeActivity, context);
                break;
            case 9:
                frameLayout = new kub(context, (byte) 0);
                frameLayout.b = new ec2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(ol.M(21.0f), ol.M(10.0f), ol.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    ec2[] ec2VarArr = (ec2[]) frameLayout.b;
                    if (i11 < ec2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ec2 ec2Var = new ec2(context, (byte) 0);
                        ec2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ec2Var.e = textPaint;
                        ec2Var.setWillNotDraw(false);
                        ec2Var.c = z;
                        if (z) {
                            i4 = 2131752180;
                        } else {
                            i4 = 2131752181;
                        }
                        ec2Var.setContentDescription(of6.M0(i4, null));
                        textPaint.setTextSize(ol.M(13.0f));
                        dc2 dc2Var = new dc2(ec2Var, context);
                        ec2Var.d = dc2Var;
                        dc2Var.setSize(ol.M(20.0f));
                        ec2Var.addView(dc2Var, sye.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = lka.k1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dc2Var.a(z2, false);
                        ec2VarArr[i11] = ec2Var;
                        ec2 ec2Var2 = ((ec2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(ec2Var2, sye.m(0.5f, -1, -1, i5, 0, 0));
                        ((ec2[]) frameLayout.b)[i11].setOnClickListener(new v6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        mubVar = frameLayout;
                        break;
                    }
                }
            case 10:
                mubVar = new pt7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                lub lubVar = new lub(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = lubVar;
                lubVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new ad9(-1, ol.M(148.0f)));
                mubVar = view;
                break;
            case 12:
                final mub mubVar2 = new mub(context, null, (byte) 0);
                mubVar2.setFocusable(false);
                mubVar2.setItemAnimator(null);
                mubVar2.setLayoutAnimation(null);
                mubVar2.setPadding(ol.M(11.0f), 0, ol.M(11.0f), 0);
                mubVar2.setClipToPadding(false);
                u86 u86Var = new u86();
                u86Var.i1(0);
                mubVar2.setLayoutManager(u86Var);
                final g0 g0Var = new g0(themeActivity, context);
                mubVar2.setAdapter(g0Var);
                mubVar2.setOnItemClickListener(new zb9() {
                    @Override
                    public final void c(int i12, View view2) {
                        vtb B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = wtb.J;
                        } else {
                            B0 = wtb.B0();
                        }
                        vtb vtbVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new mwb(vtbVar, false, 1, false, z8));
                        } else {
                            utb utbVar = (utb) g0Var2.e.get(i12);
                            int i13 = vtbVar.Z;
                            int i14 = utbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                wtb.I1(vtbVar, z7, i14, view2);
                                h14.q(vtbVar, utbVar.a);
                                wtb.K1(themeActivity2);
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
                                themeActivity2.presentFragment(new mwb(vtbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = ol.M(52.0f);
                        int i15 = left - M;
                        mub mubVar3 = mubVar2;
                        if (i15 < 0) {
                            mubVar3.A0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > mubVar3.getMeasuredWidth()) {
                                mubVar3.A0(i16 - mubVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = mubVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = mubVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                mubVar2.setOnItemLongClickListener((bc9) new j2a(this, g0Var, (byte) 11));
                mubVar2.setLayoutParams(new ad9(-1, ol.M(62.0f)));
                mubVar = mubVar2;
                break;
            case 13:
                mubVar = new hub(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                mubVar = new pqb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                mubVar = new gmb(context, i6);
                break;
            case 16:
                qo5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View u88Var = new u88(context, qo5Var, 0);
                u88Var.setImportantForAccessibility(4);
                mubVar = u88Var;
                break;
            case 17:
                View ze3Var = new ze3(context, themeActivity, themeActivity.f);
                ze3Var.setFocusable(false);
                ze3Var.setLayoutParams(new ad9(-1, -2));
                mubVar = ze3Var;
                break;
            case 19:
                mubVar = new q79(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? lc9Var = new lc9(context, null);
                lc9Var.f3 = new ArrayList();
                lc9Var.h3 = i7;
                lc9Var.setPadding(0, ol.M(12.0f), 0, ol.M(12.0f));
                lc9Var.setFocusable(false);
                lc9Var.setItemAnimator(null);
                lc9Var.setLayoutAnimation(null);
                u86 u86Var2 = new u86(0, false);
                lc9Var.g3 = u86Var2;
                lc9Var.setLayoutManager(u86Var2);
                lc9Var.setAdapter(new vr(lc9Var, (byte) 0));
                lc9Var.i(new wr(lc9Var, (byte) 0));
                lc9Var.setOnItemClickListener(new ur((Object) lc9Var, themeActivity, context, (byte) 0));
                lc9Var.G1();
                mubVar = lc9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                mubVar = new j88(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new od9(mubVar);
    }

    @Override
    public final void y(od9 od9Var) {
        boolean z;
        if (od9Var.f == 4) {
            xwb xwbVar = (xwb) od9Var.a;
            if (od9Var.b() == wtb.o) {
                z = true;
            } else {
                z = false;
            }
            xwbVar.setTypeChecked(z);
        }
    }
}
