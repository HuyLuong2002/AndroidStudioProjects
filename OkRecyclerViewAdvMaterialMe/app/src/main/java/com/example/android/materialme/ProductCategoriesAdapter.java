/*
 * Copyright (C) 2016 Google Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.android.materialme;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

import java.util.ArrayList;

class ProductCategoriesAdapter extends RecyclerView.Adapter<ProductCategoriesAdapter.SportsViewHolder> {

    //Member variables
    private GradientDrawable mGradientDrawable;
    private ArrayList<ProductCategory> mSportsData;
    private Context mContext;

    ProductCategoriesAdapter(Context context, ArrayList<ProductCategory> sportsData) {
        this.mSportsData = sportsData;
        this.mContext = context;

        //Prepare gray placeholder
        mGradientDrawable = new GradientDrawable();
        mGradientDrawable.setColor(Color.GRAY);
        mGradientDrawable.setSize(100, 50);

    }

    @Override
    public SportsViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new SportsViewHolder(mContext, LayoutInflater.from(mContext).
                inflate(R.layout.list_item, parent, false), mGradientDrawable);
    }

    @Override
    public void onBindViewHolder(SportsViewHolder holder, int position) {

        //Get the current sport
        ProductCategory currentProductCategory = mSportsData.get(position);

        //Bind the data to the views
        holder.bindTo(currentProductCategory);

    }

    @Override
    public int getItemCount() {
        return mSportsData.size();
    }

    static class SportsViewHolder extends RecyclerView.ViewHolder
            implements View.OnClickListener {

        //Member Variables for the holder data
        private TextView mTitleText;
        private TextView mInfoText;
        private ImageView mSportsImage;
        private Context mContext;
        private ProductCategory mCurrentProductCategory;
        private GradientDrawable mGradientDrawable;

        SportsViewHolder(Context context, View itemView, GradientDrawable gradientDrawable) {
            super(itemView);

            //Initialize the views
            mTitleText = (TextView) itemView.findViewById(R.id.title);
            mInfoText = (TextView) itemView.findViewById(R.id.subTitle);
            mSportsImage = (ImageView) itemView.findViewById(R.id.sportsImage);

            mContext = context;
            mGradientDrawable = gradientDrawable;

            //Set the OnClickListener to the whole view
            itemView.setOnClickListener(this);
        }

        void bindTo(ProductCategory currentProductCategory) {
            //Populate the textviews with data
            mTitleText.setText(currentProductCategory.getTitle());
            mInfoText.setText(currentProductCategory.getInfo());

            //Get the current sport
            mCurrentProductCategory = currentProductCategory;

            //Load the images into the ImageView using the Glide library
            Glide.with(mContext)
                    .load(currentProductCategory.getImageResource())
                    .into(mSportsImage);
        }

        @Override
        public void onClick(View view) {

            //Set up the detail intent
            Intent detailIntent = ProductCategory.starter(mContext, mCurrentProductCategory.getTitle(),
                    mCurrentProductCategory.getImageResource());
            //Start the detail activity
            mContext.startActivity(detailIntent);
        }
    }
}
