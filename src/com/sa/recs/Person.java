package com.sa.recs;

import co.sa.dbs.DbConsts;

public record Person(int id,String name,String email){
	@Override
	public final String toString() {
		return this.id+" "+this.name+" "+this.email;
	}
}
