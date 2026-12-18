package com.ilmlibrary.app;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;
import java.io.File;
import java.io.InputStream;
import java.io.FileOutputStream;

public class MainActivity extends Activity {
    private static final int PICK_PDF = 41;
    private ParcelFileDescriptor pfd;
    private PdfRenderer renderer;
    private int pageIndex = 0;
    private TextView status;
    private ImageView pageView;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 32, 28, 24);
        root.setBackgroundColor(Color.rgb(247,245,237));
        TextView title = new TextView(this);
        title.setText("📖  ইলম লাইব্রেরি\nILM LIBRARY");
        title.setTextColor(Color.rgb(18,60,44)); title.setTextSize(27); title.setGravity(Gravity.CENTER);
        title.setPadding(8,24,8,24); root.addView(title);
        TextView intro = new TextView(this);
        intro.setText("আপনার অফলাইন ইসলামি পাঠাগার\nআরবি • উর্দু • বাংলা");
        intro.setTextColor(Color.DKGRAY); intro.setTextSize(17); intro.setGravity(Gravity.CENTER);
        intro.setPadding(8,8,8,24); root.addView(intro);
        addCategory(root, "বেফাক বাংলাদেশ", "দরসে নিজামি পাঠ্যক্রম");
        addCategory(root, "দারুল উলুম দেওবন্দ", "পাঠ্যক্রম ও কিতাব");
        addCategory(root, "হানাফি ফতোয়া লাইব্রেরি", "নির্বাচিত ফতোয়ার কিতাব");
        Button open = new Button(this); open.setText("আমার PDF বই খুলুন"); open.setOnClickListener(v -> pickPdf()); root.addView(open);
        status = new TextView(this); status.setText("PDF পড়তে উপরের বোতামে চাপ দিন।"); status.setTextColor(Color.DKGRAY); status.setPadding(4,12,4,8); root.addView(status);
        pageView = new ImageView(this); pageView.setAdjustViewBounds(true); root.addView(pageView, new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout nav = new LinearLayout(this); nav.setGravity(Gravity.CENTER);
        Button prev = new Button(this); prev.setText("আগের পৃষ্ঠা"); prev.setOnClickListener(v -> showPage(pageIndex-1));
        Button next = new Button(this); next.setText("পরের পৃষ্ঠা"); next.setOnClickListener(v -> showPage(pageIndex+1));
        nav.addView(prev); nav.addView(next); root.addView(nav);
        setContentView(root);
    }
    private void addCategory(LinearLayout root, String name, String detail) {
        TextView item = new TextView(this); item.setText(name + "\n" + detail); item.setTextSize(18);
        item.setTextColor(Color.rgb(18,60,44)); item.setBackgroundColor(Color.WHITE); item.setPadding(18,16,18,16);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,6,0,6); root.addView(item,lp);
    }
    private void pickPdf() { Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT); i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("application/pdf"); startActivityForResult(i,PICK_PDF); }
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data) {
        super.onActivityResult(requestCode,resultCode,data);
        if(requestCode==PICK_PDF && resultCode==RESULT_OK && data!=null) {
            try {
                if(renderer!=null) renderer.close(); if(pfd!=null) pfd.close();
                pfd=getContentResolver().openFileDescriptor(data.getData(),"r"); renderer=new PdfRenderer(pfd); pageIndex=0; showPage(0);
            } catch(Exception e) { Toast.makeText(this,"PDF খোলা যায়নি: "+e.getMessage(),Toast.LENGTH_LONG).show(); }
        }
    }
    private void showPage(int index) {
        if(renderer==null) { status.setText("আগে একটি PDF বই নির্বাচন করুন।"); return; }
        if(index<0 || index>=renderer.getPageCount()) return;
        try { PdfRenderer.Page page=renderer.openPage(index); android.graphics.Bitmap bitmap=android.graphics.Bitmap.createBitmap(page.getWidth(),page.getHeight(),android.graphics.Bitmap.Config.ARGB_8888); page.render(bitmap,null,null,PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY); pageView.setImageBitmap(bitmap); pageIndex=index; status.setText("পৃষ্ঠা "+(index+1)+" / "+renderer.getPageCount()); page.close(); }
        catch(Exception e) { status.setText("পৃষ্ঠা দেখানো যায়নি।"); }
    }
    @Override protected void onDestroy() { super.onDestroy(); try { if(renderer!=null) renderer.close(); if(pfd!=null) pfd.close(); } catch(Exception ignored) {} }
}
