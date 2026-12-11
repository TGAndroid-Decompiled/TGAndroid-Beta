package org.telegram.ui.web;

import android.os.AsyncTask;
import java.io.File;
public class HttpGetFileTask extends AsyncTask<String, Void, File> {
    private xkc doneCallback;
    private Exception exception;
    private File file;
    private long max_size = -1;
    private String overrideExt;
    private xkc progressCallback;

    public HttpGetFileTask(xkc xkcVar, xkc xkcVar2) {
        this.doneCallback = xkcVar;
        this.progressCallback = xkcVar2;
    }

    public void lambda$doInBackground$0(float f) {
        this.progressCallback.a(Float.valueOf(f));
    }

    public void lambda$doInBackground$1() {
        this.progressCallback.a(Float.valueOf(1.0f));
    }

    @Override
    public java.io.File doInBackground(java.lang.String... r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.web.HttpGetFileTask.doInBackground(java.lang.String[]):java.io.File");
    }

    @Override
    public void onPostExecute(File file) {
        xkc xkcVar = this.doneCallback;
        if (xkcVar != null) {
            if (this.exception == null) {
                xkcVar.a(file);
            } else {
                xkcVar.a(null);
            }
        }
    }

    public HttpGetFileTask setDestFile(File file) {
        this.file = file;
        return this;
    }

    public HttpGetFileTask setMaxSize(long j) {
        this.max_size = j;
        return this;
    }

    public HttpGetFileTask setOverrideExtension(String str) {
        this.overrideExt = str;
        return this;
    }
}
