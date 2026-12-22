package com.voting.pojos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;


//@Getter
//@Setter
//@ToString

//@RequiredArgsConstructor
//@EqualsAndHashCode

@AllArgsConstructor
@Data

public class Candidate {
	
	private int id;
	private String name;
	private String party;
	private int votes;
}
