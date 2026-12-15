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
public final class f0 extends zf9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
    public final void t(bh9 bh9Var, int i) {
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
        int i16 = bh9Var.f;
        View view = bh9Var.a;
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
                                                            zw7 zw7Var = (zw7) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    zw7Var.b(fi6.M0(2131748930, null), fi6.M0(2131748929, null), 2131232039, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (vxb.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = vxb.z0();
                                                            } else {
                                                                M03 = fi6.M0(2131753769, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = vxb.o;
                                                                if (i17 == 1) {
                                                                    M04 = fi6.M0(2131753773, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = fi6.M0(2131753772, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = fi6.M0(2131753782, "AutoNightAdaptive");
                                                                }
                                                                M03 = go4.x(M04, " ", M03);
                                                            }
                                                            zw7Var.b(fi6.M0(2131753770, "AutoNightTheme"), M03, 2131231851, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            ag9 ag9Var = (ag9) view;
                                                            g0 g0Var = (g0) ag9Var.getAdapter();
                                                            g0Var.f();
                                                            int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = g0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((lb6) ag9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                myb mybVar = (myb) view;
                                                int i18 = themeActivity.m0;
                                                if (i18 == 1) {
                                                    i13 = 2131748183;
                                                } else if (i18 == 2) {
                                                    i13 = 2131748185;
                                                } else {
                                                    i13 = 2131748187;
                                                }
                                                mybVar.d(fi6.M0(i13, null), false);
                                                return;
                                            }
                                            ((xb8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        gb9 gb9Var = (gb9) view;
                                        if (i == themeActivity.I) {
                                            gb9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            gb9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((vf3) view).a();
                                    return;
                                }
                                pub pubVar = (pub) view;
                                pubVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    pubVar.setSubtitle(null);
                                    int i19 = vxb.k6;
                                    pubVar.g(i19, i19);
                                    String M05 = fi6.M0(2131752525, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    pubVar.o(2131232076, M05, z2);
                                    return;
                                } else if (i != themeActivity.C0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                pubVar.g(vxb.D5, vxb.A6);
                                                pubVar.o(2131232048, fi6.M0(2131744417, null), true);
                                                pubVar.setSubtitle(fi6.M0(2131744416, null));
                                                pubVar.s = 64;
                                                pubVar.x = (byte) 60;
                                                pubVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.E0) {
                                                pubVar.g(vxb.D5, vxb.A6);
                                                pubVar.o(2131232047, fi6.M0(2131744864, null), false);
                                                pubVar.setSubtitle(fi6.M0(2131744890, null));
                                                pubVar.s = 64;
                                                pubVar.x = (byte) 60;
                                                pubVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        pubVar.g(vxb.D5, vxb.A6);
                                        pubVar.o(2131232024, fi6.M0(2131748584, null), true);
                                        pubVar.setSubtitle(fi6.M0(2131748583, null));
                                        pubVar.x = (byte) 60;
                                        pubVar.s = 64;
                                        pubVar.y = 20;
                                        return;
                                    }
                                    pubVar.setSubtitle(null);
                                    int i20 = vxb.k6;
                                    pubVar.g(i20, i20);
                                    pubVar.o(2131232107, fi6.M0(2131751671, null), false);
                                    return;
                                } else {
                                    pubVar.setSubtitle(null);
                                    int i21 = vxb.k6;
                                    pubVar.g(i21, i21);
                                    pubVar.o(2131232410, fi6.M0(2131751240, null), true);
                                    return;
                                }
                            }
                            tub tubVar = (tub) view;
                            if (i == themeActivity.Y) {
                                tubVar.f(fi6.M0(2131753777, "AutoNightLocation"), vxb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                tubVar.f(fi6.M0(2131751116, "EnableAnimations"), ij7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                tubVar.f(fi6.M0(2131745266, "SendByEnter"), ij7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    tubVar.g(fi6.M0(2131746069, "RaiseToListen"), fi6.M0(2131746068, "RaiseToListenInfo"), doa.o0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            tubVar.f(fi6.M0(2131747074, null), doa.B0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                tubVar.g(fi6.M0(2131744964, null), fi6.M0(2131744963, null), themeActivity.getMessagesController().h5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            tubVar.g(fi6.M0(2131751397, "DirectShare"), fi6.M0(2131751396, "DirectShareInfo"), doa.t0, false, true);
                                            return;
                                        }
                                    }
                                    tubVar.g(fi6.M0(2131747073, null), fi6.M0(2131747072, "PauseMusicOnRecordInfo"), doa.A0, true, true);
                                    return;
                                } else {
                                    tubVar.g(fi6.M0(2131747895, "NextMediaTap"), fi6.M0(2131747894, "NextMediaTapInfo"), doa.p0, true, true);
                                    return;
                                }
                            } else {
                                tubVar.g(fi6.M0(2131746067, "RaiseToSpeak"), fi6.M0(2131746066, "RaiseToSpeakInfo"), doa.n0, true, true);
                                return;
                            }
                        }
                        ((l01) view).setProgress(vxb.q);
                        return;
                    }
                    tl5 tl5Var = (tl5) view;
                    if (i == themeActivity.X) {
                        tl5Var.setText(fi6.M0(2131753774, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        tl5Var.setText(fi6.M0(2131753781, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        tl5Var.setText(fi6.M0(2131753775, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        tl5Var.setText(fi6.M0(2131745623, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.n0) {
                        if (themeActivity.f == 3) {
                            tl5Var.setText(fi6.M0(2131752814, "BuildMyOwnTheme"));
                            return;
                        } else {
                            tl5Var.setText(fi6.M0(2131751970, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        tl5Var.setText(fi6.M0(2131743747, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.q0) {
                        tl5Var.setText(fi6.M0(2131752184, "ChatList"));
                        return;
                    } else if (i == themeActivity.o0) {
                        tl5Var.setText(fi6.M0(2131752815, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.x0) {
                        tl5Var.setText(fi6.M0(2131752181, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.A0) {
                        tl5Var.setText(fi6.M0(2131745285, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.M0) {
                        tl5Var.setText(fi6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.K0) {
                        tl5Var.setText(fi6.M0(2131747407, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.J0) {
                        tl5Var.setText(fi6.M0(2131748378, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.j0) {
                        tl5Var.setText(fi6.M0(2131748189, null));
                        return;
                    } else {
                        return;
                    }
                }
                b1c b1cVar = (b1c) view;
                if (i == themeActivity.S) {
                    String M06 = fi6.M0(2131753779, "AutoNightDisabled");
                    if (vxb.o == 0) {
                        z2 = true;
                    }
                    b1cVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = fi6.M0(2131753773, "AutoNightScheduled");
                    if (vxb.o == 1) {
                        z2 = true;
                    }
                    b1cVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = fi6.M0(2131753782, "AutoNightAdaptive");
                    if (vxb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    b1cVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = fi6.M0(2131753772, "AutoNightSystemDefault");
                    if (vxb.o != 3) {
                        z3 = false;
                    }
                    b1cVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            fvb fvbVar = (fvb) view;
            fvbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                fvbVar.setText(fi6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (vxb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                fvbVar.setText(ThemeActivity.y0());
                return;
            } else if (i == themeActivity.z0) {
                fvbVar.setText(fi6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.L0) {
                fvbVar.setText(fi6.M0(2131748583, "LiteModeInfo"));
                return;
            } else {
                fvbVar.setFixedSize(12);
                fvbVar.setText("");
                return;
            }
        }
        nwb nwbVar = (nwb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (vxb.o != 0 && vxb.J != null) {
                nwbVar.c(fi6.M0(2131753770, null), vxb.z0(), false, false);
            } else {
                nwbVar.c(fi6.M0(2131753770, null), fi6.M0(2131753769, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i22 = vxb.r;
            int i23 = i22 / 60;
            nwbVar.c(fi6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i24 = vxb.s;
            int i25 = i24 / 60;
            nwbVar.c(fi6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i25), Integer.valueOf(i24 - (i25 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            nwbVar.c(fi6.M0(2131753767, "AutoNightUpdateLocation"), vxb.w, false, false);
        } else if (i == themeActivity.R) {
            int i26 = ij7.e1().getInt("sortContactsBy", 0);
            if (i26 == 0) {
                M02 = fi6.M0(2131751559, "Default");
            } else if (i26 == 1) {
                M02 = fi6.M0(2131744921, "FirstName");
            } else {
                M02 = fi6.M0(2131744920, "LastName");
            }
            nwbVar.c(fi6.M0(2131744925, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            nwbVar.b(fi6.M0(2131748985, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i27 = doa.o1;
            if (i27 == 0) {
                M0 = fi6.M0(2131751325, "DistanceUnitsAutomatic");
            } else if (i27 == 1) {
                M0 = fi6.M0(2131751324, "DistanceUnitsKilometers");
            } else {
                M0 = fi6.M0(2131751323, "DistanceUnitsMiles");
            }
            String M010 = fi6.M0(2131751326, "DistanceUnits");
            boolean z4 = themeActivity.T0;
            if (themeActivity.I0 < 0) {
                z3 = false;
            }
            nwbVar.c(M010, M0, z4, z3);
            themeActivity.T0 = false;
        } else if (i == themeActivity.M) {
            nwbVar.c(fi6.M0(2131745439, null), v4a.a().a, themeActivity.U0, false);
        } else if (i == themeActivity.N) {
            String M011 = fi6.M0(2131748150, null);
            if (doa.q0) {
                i3 = 2131748148;
            } else {
                i3 = 2131748149;
            }
            nwbVar.c(M011, fi6.M0(i3, null), themeActivity.S0, false);
            themeActivity.S0 = false;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        kd7 kd7Var;
        int i6;
        dr5 dr5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                kd7Var = new nwb(context);
                break;
            case 2:
                kd7Var = new fvb(context);
                break;
            case 3:
                kd7Var = new wla(context, (ms9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                xyb.X(textView, vxb.A6, null);
                zs8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (fi6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = fi6.a0;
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
                frameLayout.addView(textView, x2f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                xyb.s(imageView, vxb.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232789);
                if (!fi6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, x2f.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                kd7Var = frameLayout;
                break;
            case 5:
                kd7Var = new tl5(context);
                break;
            case 6:
                kd7Var = new iyb(this, context);
                break;
            case 7:
                kd7Var = new tub(context);
                break;
            case 8:
                kd7Var = new qyb(themeActivity, context);
                break;
            case 9:
                frameLayout = new jyb(context, (byte) 0);
                frameLayout.b = new rc2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    rc2[] rc2VarArr = (rc2[]) frameLayout.b;
                    if (i11 >= rc2VarArr.length) {
                        kd7Var = frameLayout;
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
                        rc2Var.setContentDescription(fi6.M0(i4, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        qc2 qc2Var = new qc2(rc2Var, context);
                        rc2Var.d = qc2Var;
                        qc2Var.setSize(bm.M(20.0f));
                        rc2Var.addView(qc2Var, x2f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = doa.l1;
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
                        frameLayout.addView(rc2Var2, x2f.m(0.5f, -1, -1, i5, 0, 0));
                        ((rc2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    }
                }
            case 10:
                kd7Var = new zw7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                kyb kybVar = new kyb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = kybVar;
                kybVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new ng9(-1, bm.M(148.0f)));
                kd7Var = view;
                break;
            case 12:
                final lyb lybVar = new lyb(context, null, (byte) 0);
                lybVar.setFocusable(false);
                lybVar.setItemAnimator(null);
                lybVar.setLayoutAnimation(null);
                lybVar.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                lybVar.setClipToPadding(false);
                lb6 lb6Var = new lb6();
                lb6Var.i1(0);
                lybVar.setLayoutManager(lb6Var);
                final g0 g0Var = new g0(themeActivity, context);
                lybVar.setAdapter(g0Var);
                lybVar.setOnItemClickListener(new of9() {
                    @Override
                    public final void c(int i12, View view2) {
                        uxb A0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            A0 = vxb.J;
                        } else {
                            A0 = vxb.A0();
                        }
                        uxb uxbVar = A0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new p0c(uxbVar, false, 1, false, z8));
                        } else {
                            txb txbVar = (txb) g0Var2.e.get(i12);
                            int i13 = uxbVar.Z;
                            int i14 = txbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                vxb.J1(uxbVar, z7, i14, view2);
                                c24.q(uxbVar, txbVar.a);
                                vxb.L1(themeActivity2);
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
                                themeActivity2.presentFragment(new p0c(uxbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = bm.M(52.0f);
                        int i15 = left - M;
                        lyb lybVar2 = lybVar;
                        if (i15 < 0) {
                            lybVar2.B0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > lybVar2.getMeasuredWidth()) {
                                lybVar2.B0(i16 - lybVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = lybVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = lybVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                lybVar.setOnItemLongClickListener((qf9) new u0a(this, g0Var, (byte) 14));
                lybVar.setLayoutParams(new ng9(-1, bm.M(62.0f)));
                kd7Var = lybVar;
                break;
            case 13:
                frameLayout = new gyb(themeActivity, context);
                kd7Var = frameLayout;
                break;
            case 14:
            case 18:
            default:
                kd7Var = new pub(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new fqb(context, i6);
                kd7Var = frameLayout;
                break;
            case 16:
                dr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                frameLayout = new ic8(context, dr5Var, 0);
                frameLayout.setImportantForAccessibility(4);
                kd7Var = frameLayout;
                break;
            case 17:
                frameLayout = new vf3(context, themeActivity, themeActivity.f);
                frameLayout.setFocusable(false);
                frameLayout.setLayoutParams(new ng9(-1, -2));
                kd7Var = frameLayout;
                break;
            case 19:
                kd7Var = new gb9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new ag9(context, null);
                frameLayout.g3 = new ArrayList();
                frameLayout.i3 = i7;
                frameLayout.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                frameLayout.setFocusable(false);
                frameLayout.setItemAnimator(null);
                frameLayout.setLayoutAnimation(null);
                lb6 lb6Var2 = new lb6(0, false);
                frameLayout.h3 = lb6Var2;
                frameLayout.setLayoutManager(lb6Var2);
                frameLayout.setAdapter(new js(frameLayout, (byte) 0));
                frameLayout.i(new ks(frameLayout, (byte) 0));
                frameLayout.setOnItemClickListener(new is((Object) frameLayout, themeActivity, context, (byte) 0));
                frameLayout.G1();
                kd7Var = frameLayout;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                kd7Var = new xb8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                kd7 kd7Var2 = new kd7(context);
                kd7Var2.setDelegate(new u0a(this, kd7Var2, (byte) 13));
                kd7Var = kd7Var2;
                break;
            case 23:
                ?? fvbVar = new fvb(context);
                fvbVar.E = -1;
                fvbVar.F = 1.0f;
                kd7Var = fvbVar;
                break;
        }
        return new bh9(kd7Var);
    }

    @Override
    public final void y(bh9 bh9Var) {
        boolean z;
        if (bh9Var.f == 4) {
            b1c b1cVar = (b1c) bh9Var.a;
            if (bh9Var.b() == vxb.o) {
                z = true;
            } else {
                z = false;
            }
            b1cVar.setTypeChecked(z);
        }
    }
}
