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
public final class f0 extends be9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.K0;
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
            if (i != themeActivity.g0 && i != themeActivity.a0 && i != themeActivity.v0 && i != themeActivity.B0 && i != themeActivity.H0) {
                if (i != themeActivity.s0 && i != themeActivity.W && i != themeActivity.d0 && i != themeActivity.P && i != themeActivity.i0 && i != themeActivity.o0 && i != themeActivity.l0 && i != themeActivity.K && i != themeActivity.J0 && i != themeActivity.z0 && i != themeActivity.C0 && i != themeActivity.D0 && i != themeActivity.E0) {
                    if (i != themeActivity.S && i != themeActivity.T && i != themeActivity.U && i != themeActivity.V) {
                        if (i != themeActivity.X && i != themeActivity.e0 && i != themeActivity.h0 && i != themeActivity.y && i != themeActivity.j0 && i != themeActivity.x && i != themeActivity.m0 && i != themeActivity.k0 && i != themeActivity.t0 && i != themeActivity.w0 && i != themeActivity.I0 && i != themeActivity.F0 && i != themeActivity.G0) {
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
                                                                    if (i != i10 && i != themeActivity.y0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.A0) {
                                                                                    if (i == themeActivity.u0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.x0) {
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
    public final void t(ef9 ef9Var, int i) {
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
        int i15 = ef9Var.f;
        View view = ef9Var.a;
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
                                                        jv7 jv7Var = (jv7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                jv7Var.b(fg6.M0(2131748956, null), fg6.M0(2131748955, null), 2131232037, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (svb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = svb.B0();
                                                        } else {
                                                            M03 = fg6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = svb.o;
                                                            if (i16 == 1) {
                                                                M04 = fg6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = fg6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = fg6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = xg4.y(M04, " ", M03);
                                                        }
                                                        jv7Var.b(fg6.M0(2131753769, "AutoNightTheme"), M03, 2131231850, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        ce9 ce9Var = (ce9) view;
                                                        g0 g0Var = (g0) ce9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((l96) ce9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - ul.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((z98) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        j99 j99Var = (j99) view;
                                        if (i == themeActivity.I) {
                                            j99Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            j99Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((ff3) view).a();
                                    return;
                                }
                                ksb ksbVar = (ksb) view;
                                ksbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    ksbVar.setSubtitle(null);
                                    int i17 = svb.q6;
                                    ksbVar.g(i17, i17);
                                    String M05 = fg6.M0(2131752524, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    ksbVar.o(2131232074, M05, z2);
                                    return;
                                } else if (i != themeActivity.y0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                ksbVar.g(svb.J5, svb.G6);
                                                ksbVar.o(2131232046, fg6.M0(2131744456, null), true);
                                                ksbVar.setSubtitle(fg6.M0(2131744455, null));
                                                ksbVar.s = 64;
                                                ksbVar.w = (byte) 60;
                                                ksbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.A0) {
                                                ksbVar.g(svb.J5, svb.G6);
                                                ksbVar.o(2131232045, fg6.M0(2131744903, null), false);
                                                ksbVar.setSubtitle(fg6.M0(2131744929, null));
                                                ksbVar.s = 64;
                                                ksbVar.w = (byte) 60;
                                                ksbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        ksbVar.g(svb.J5, svb.G6);
                                        ksbVar.o(2131232022, fg6.M0(2131748610, null), true);
                                        ksbVar.setSubtitle(fg6.M0(2131748609, null));
                                        ksbVar.w = (byte) 60;
                                        ksbVar.s = 64;
                                        ksbVar.x = 20;
                                        return;
                                    }
                                    ksbVar.setSubtitle(null);
                                    int i18 = svb.q6;
                                    ksbVar.g(i18, i18);
                                    ksbVar.o(2131232105, fg6.M0(2131751670, null), false);
                                    return;
                                } else {
                                    ksbVar.setSubtitle(null);
                                    int i19 = svb.q6;
                                    ksbVar.g(i19, i19);
                                    ksbVar.o(2131232408, fg6.M0(2131751239, null), true);
                                    return;
                                }
                            }
                            osb osbVar = (osb) view;
                            if (i == themeActivity.Y) {
                                osbVar.f(fg6.M0(2131753776, "AutoNightLocation"), svb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                osbVar.f(fg6.M0(2131751115, "EnableAnimations"), qh7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                osbVar.f(fg6.M0(2131745305, "SendByEnter"), qh7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    osbVar.g(fg6.M0(2131746102, "RaiseToListen"), fg6.M0(2131746101, "RaiseToListenInfo"), fma.o0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            osbVar.f(fg6.M0(2131747107, null), fma.B0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                osbVar.g(fg6.M0(2131745003, null), fg6.M0(2131745002, null), themeActivity.getMessagesController().h5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            osbVar.g(fg6.M0(2131751396, "DirectShare"), fg6.M0(2131751395, "DirectShareInfo"), fma.t0, false, true);
                                            return;
                                        }
                                    }
                                    osbVar.g(fg6.M0(2131747106, null), fg6.M0(2131747105, "PauseMusicOnRecordInfo"), fma.A0, true, true);
                                    return;
                                } else {
                                    osbVar.g(fg6.M0(2131747928, "NextMediaTap"), fg6.M0(2131747927, "NextMediaTapInfo"), fma.p0, true, true);
                                    return;
                                }
                            } else {
                                osbVar.g(fg6.M0(2131746100, "RaiseToSpeak"), fg6.M0(2131746099, "RaiseToSpeakInfo"), fma.n0, true, true);
                                return;
                            }
                        }
                        ((g01) view).setProgress(svb.q);
                        return;
                    }
                    vj5 vj5Var = (vj5) view;
                    if (i == themeActivity.X) {
                        vj5Var.setText(fg6.M0(2131753773, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        vj5Var.setText(fg6.M0(2131753780, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        vj5Var.setText(fg6.M0(2131753774, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        vj5Var.setText(fg6.M0(2131745656, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            vj5Var.setText(fg6.M0(2131752813, "BuildMyOwnTheme"));
                            return;
                        } else {
                            vj5Var.setText(fg6.M0(2131751969, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        vj5Var.setText(fg6.M0(2131743786, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        vj5Var.setText(fg6.M0(2131752183, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        vj5Var.setText(fg6.M0(2131752814, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.t0) {
                        vj5Var.setText(fg6.M0(2131752180, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.w0) {
                        vj5Var.setText(fg6.M0(2131745324, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.I0) {
                        vj5Var.setText(fg6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.G0) {
                        vj5Var.setText(fg6.M0(2131747440, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.F0) {
                        vj5Var.setText(fg6.M0(2131748404, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                vyb vybVar = (vyb) view;
                if (i == themeActivity.S) {
                    String M06 = fg6.M0(2131753778, "AutoNightDisabled");
                    if (svb.o == 0) {
                        z2 = true;
                    }
                    vybVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = fg6.M0(2131753772, "AutoNightScheduled");
                    if (svb.o == 1) {
                        z2 = true;
                    }
                    vybVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = fg6.M0(2131753781, "AutoNightAdaptive");
                    if (svb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    vybVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = fg6.M0(2131753771, "AutoNightSystemDefault");
                    if (svb.o != 3) {
                        z3 = false;
                    }
                    vybVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            atb atbVar = (atb) view;
            atbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                atbVar.setText(fg6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (svb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                atbVar.setText(ThemeActivity.x0());
                return;
            } else if (i == themeActivity.v0) {
                atbVar.setText(fg6.M0(2131752179, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.H0) {
                atbVar.setText(fg6.M0(2131748609, "LiteModeInfo"));
                return;
            } else {
                atbVar.setFixedSize(12);
                atbVar.setText("");
                return;
            }
        }
        iub iubVar = (iub) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (svb.o != 0 && svb.J != null) {
                iubVar.c(fg6.M0(2131753769, null), svb.B0(), false, false);
            } else {
                iubVar.c(fg6.M0(2131753769, null), fg6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = svb.r;
            int i21 = i20 / 60;
            iubVar.c(fg6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = svb.s;
            int i23 = i22 / 60;
            iubVar.c(fg6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            iubVar.c(fg6.M0(2131753766, "AutoNightUpdateLocation"), svb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = qh7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = fg6.M0(2131751558, "Default");
            } else if (i24 == 1) {
                M02 = fg6.M0(2131744960, "FirstName");
            } else {
                M02 = fg6.M0(2131744959, "LastName");
            }
            iubVar.c(fg6.M0(2131744964, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            iubVar.b(fg6.M0(2131749011, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = fma.n1;
            if (i25 == 0) {
                M0 = fg6.M0(2131751324, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = fg6.M0(2131751323, "DistanceUnitsKilometers");
            } else {
                M0 = fg6.M0(2131751322, "DistanceUnitsMiles");
            }
            String M010 = fg6.M0(2131751325, "DistanceUnits");
            boolean z4 = themeActivity.P0;
            if (themeActivity.E0 < 0) {
                z3 = false;
            }
            iubVar.c(M010, M0, z4, z3);
            themeActivity.P0 = false;
        } else if (i == themeActivity.M) {
            iubVar.c(fg6.M0(2131745472, null), d3a.a().a, themeActivity.Q0, false);
        } else if (i == themeActivity.N) {
            String M011 = fg6.M0(2131748183, null);
            if (fma.q0) {
                i3 = 2131748181;
            } else {
                i3 = 2131748182;
            }
            iubVar.c(M011, fg6.M0(i3, null), themeActivity.O0, false);
            themeActivity.O0 = false;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        iwb iwbVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        fp5 fp5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                iwbVar = new iub(context);
                break;
            case 2:
                iwbVar = new atb(context);
                break;
            case 3:
                iwbVar = new xja(context, (to9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                qwb.X(textView, svb.G6, null);
                er8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (fg6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = fg6.a0;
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
                frameLayout.addView(textView, n0f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                qwb.s(imageView, svb.Bi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232786);
                if (!fg6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, n0f.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                iwbVar = frameLayout;
                break;
            case 5:
                iwbVar = new vj5(context);
                break;
            case 6:
                iwbVar = new fwb(this, context);
                break;
            case 7:
                iwbVar = new osb(context);
                break;
            case 8:
                iwbVar = new jwb(themeActivity, context);
                break;
            case 9:
                frameLayout = new gwb(context, (byte) 0);
                frameLayout.b = new jc2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(ul.M(21.0f), ul.M(10.0f), ul.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    jc2[] jc2VarArr = (jc2[]) frameLayout.b;
                    if (i11 < jc2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        jc2 jc2Var = new jc2(context, (byte) 0);
                        jc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        jc2Var.e = textPaint;
                        jc2Var.setWillNotDraw(false);
                        jc2Var.c = z;
                        if (z) {
                            i4 = 2131752181;
                        } else {
                            i4 = 2131752182;
                        }
                        jc2Var.setContentDescription(fg6.M0(i4, null));
                        textPaint.setTextSize(ul.M(13.0f));
                        ic2 ic2Var = new ic2(jc2Var, context);
                        jc2Var.d = ic2Var;
                        ic2Var.setSize(ul.M(20.0f));
                        jc2Var.addView(ic2Var, n0f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = fma.k1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ic2Var.a(z2, false);
                        jc2VarArr[i11] = jc2Var;
                        jc2 jc2Var2 = ((jc2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(jc2Var2, n0f.m(0.5f, -1, -1, i5, 0, 0));
                        ((jc2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        iwbVar = frameLayout;
                        break;
                    }
                }
            case 10:
                iwbVar = new jv7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                hwb hwbVar = new hwb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = hwbVar;
                hwbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new qe9(-1, ul.M(148.0f)));
                iwbVar = view;
                break;
            case 12:
                final iwb iwbVar2 = new iwb(context, null, (byte) 0);
                iwbVar2.setFocusable(false);
                iwbVar2.setItemAnimator(null);
                iwbVar2.setLayoutAnimation(null);
                iwbVar2.setPadding(ul.M(11.0f), 0, ul.M(11.0f), 0);
                iwbVar2.setClipToPadding(false);
                l96 l96Var = new l96();
                l96Var.i1(0);
                iwbVar2.setLayoutManager(l96Var);
                final g0 g0Var = new g0(themeActivity, context);
                iwbVar2.setAdapter(g0Var);
                iwbVar2.setOnItemClickListener(new qd9() {
                    @Override
                    public final void d(int i12, View view2) {
                        rvb C0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            C0 = svb.J;
                        } else {
                            C0 = svb.C0();
                        }
                        rvb rvbVar = C0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new jyb(rvbVar, false, 1, false, z8));
                        } else {
                            qvb qvbVar = (qvb) g0Var2.e.get(i12);
                            int i13 = rvbVar.Z;
                            int i14 = qvbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                svb.K1(rvbVar, z7, i14, view2);
                                m14.q(rvbVar, qvbVar.a);
                                svb.M1(themeActivity2);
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
                                themeActivity2.presentFragment(new jyb(rvbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = ul.M(52.0f);
                        int i15 = left - M;
                        iwb iwbVar3 = iwbVar2;
                        if (i15 < 0) {
                            iwbVar3.A0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > iwbVar3.getMeasuredWidth()) {
                                iwbVar3.A0(i16 - iwbVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = iwbVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = iwbVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                iwbVar2.setOnItemLongClickListener((sd9) new b7a(this, g0Var, (byte) 11));
                iwbVar2.setLayoutParams(new qe9(-1, ul.M(62.0f)));
                iwbVar = iwbVar2;
                break;
            case 13:
                iwbVar = new dwb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                iwbVar = new ksb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                iwbVar = new cob(context, i6);
                break;
            case 16:
                fp5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View ka8Var = new ka8(context, fp5Var, 0);
                ka8Var.setImportantForAccessibility(4);
                iwbVar = ka8Var;
                break;
            case 17:
                View ff3Var = new ff3(context, themeActivity, themeActivity.f);
                ff3Var.setFocusable(false);
                ff3Var.setLayoutParams(new qe9(-1, -2));
                iwbVar = ff3Var;
                break;
            case 19:
                iwbVar = new j99(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? ce9Var = new ce9(context, null);
                ce9Var.g3 = new ArrayList();
                ce9Var.i3 = i7;
                ce9Var.setPadding(0, ul.M(12.0f), 0, ul.M(12.0f));
                ce9Var.setFocusable(false);
                ce9Var.setItemAnimator(null);
                ce9Var.setLayoutAnimation(null);
                l96 l96Var2 = new l96(0, false);
                ce9Var.h3 = l96Var2;
                ce9Var.setLayoutManager(l96Var2);
                ce9Var.setAdapter(new bs(ce9Var, (byte) 0));
                ce9Var.i(new cs(ce9Var, (byte) 0));
                ce9Var.setOnItemClickListener(new as((Object) ce9Var, themeActivity, context, (byte) 0));
                ce9Var.G1();
                iwbVar = ce9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                iwbVar = new z98(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new ef9(iwbVar);
    }

    @Override
    public final void y(ef9 ef9Var) {
        boolean z;
        if (ef9Var.f == 4) {
            vyb vybVar = (vyb) ef9Var.a;
            if (ef9Var.b() == svb.o) {
                z = true;
            } else {
                z = false;
            }
            vybVar.setTypeChecked(z);
        }
    }
}
